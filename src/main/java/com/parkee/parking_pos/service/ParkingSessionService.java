package com.parkee.parking_pos.service;

import com.parkee.parking_pos.dto.request.ParkingSessionPaymentRequest;
import com.parkee.parking_pos.dto.request.ParkingSessionRequest;
import com.parkee.parking_pos.dto.response.ParkingSessionPaymentResponse;
import com.parkee.parking_pos.dto.response.ParkingSessionResponse;
import com.parkee.parking_pos.dto.response.MembershipResponse;
import com.parkee.parking_pos.entity.Membership;
import com.parkee.parking_pos.entity.ParkingSession;
import com.parkee.parking_pos.entity.Payment;
import com.parkee.parking_pos.entity.Promo;
import com.parkee.parking_pos.exception.InvalidRequestException;
import com.parkee.parking_pos.exception.ResourceNotFoundException;
import com.parkee.parking_pos.mapper.MembershipMapper;
import com.parkee.parking_pos.mapper.ParkingSessionMapper;
import com.parkee.parking_pos.repository.ParkingSessionRepository;
import com.parkee.parking_pos.util.ParkingDurationGenerator;
import com.parkee.parking_pos.util.TicketNumberGenerator;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.Optional;

@Service
public class ParkingSessionService {

    private final ParkingSessionRepository parkingSessionRepository;

    private final MembershipService membershipService;

    private final PaymentService paymentService;

    private final PromoService promoService;

    public ParkingSessionService(ParkingSessionRepository parkingSessionRepository, MembershipService membershipService, PaymentService paymentService, PromoService promoService) {
        this.parkingSessionRepository = parkingSessionRepository;
        this.membershipService = membershipService;
        this.paymentService = paymentService;
        this.promoService = promoService;
    }

    public ParkingSessionResponse createParkingSession(ParkingSessionRequest parkingSessionRequest) {
        MembershipResponse membershipResponse = membershipService.getMembershipByVehicleLicenseAndType(parkingSessionRequest.getVehicleLicenseNumber(), parkingSessionRequest.getVehicleType());
        if (membershipResponse.getStatus().equals("PARKING")) {
            throw new InvalidRequestException("Member is parking");
        }
        if (membershipResponse.getExpiration().isBefore(OffsetDateTime.now())) {
            throw new InvalidRequestException("Membership is expired");
        }
        ParkingSession parkingSession = new ParkingSession();
        Membership membership = MembershipMapper.toMembership(membershipResponse);
        String ticketNumber = TicketNumberGenerator.generateTicketNumber(membershipResponse.getVehicleType(), membershipResponse.getVehicleLicenseNumber(), OffsetDateTime.now());
        parkingSession.setTicketNumber(ticketNumber);
        parkingSession.setMembership(membership);
        parkingSession.setPlace(parkingSessionRequest.getPlace());
        parkingSession.setSessionPrice(parkingSessionRequest.getSessionPrice());
        ParkingSession result = parkingSessionRepository.save(parkingSession);
        membership = membershipService.patchMembershipAfterCreateTicket(membership);
        membershipResponse.setStatus(membership.getStatus());
        membershipResponse.setTotalParking(membership.getTotalParking());
        return ParkingSessionMapper.toParkingSessionResponse(result, membershipResponse, Optional.empty(), Optional.of(3000L), Optional.of(0), Optional.empty());
    }

    public ParkingSessionResponse getSessionByVehicleLicenseTypeAndPlace(String licenseNumber, String vehicleType, String place) {
        Membership membership = membershipService.findMembershipByVehicleLicenseAndType(licenseNumber, vehicleType);
        Optional<ParkingSession> parkingSession = membership.getParkingSessions().stream().filter(r -> "CHECKED_IN".equals(r.getStatus()) && place.equals(r.getPlace())).findFirst();
        if (parkingSession.isEmpty()) {
            throw new ResourceNotFoundException("Parking session is not found");
        }
        Optional<Promo> promo = promoService.getPromo();
        OffsetDateTime timeNow = OffsetDateTime.now();
        long price = ParkingDurationGenerator.GeneratePrice(parkingSession.get().getCheckInAt(), timeNow, parkingSession.get().getSessionPrice(), promo);
        Integer duration = ParkingDurationGenerator.GenerateParkingDuration(parkingSession.get().getCheckInAt(), timeNow);
        MembershipResponse membershipResponse = MembershipMapper.toMembershipResponse(membership);
        return ParkingSessionMapper.toParkingSessionResponse(parkingSession.get(), membershipResponse, Optional.of(timeNow), Optional.of(price), Optional.of(duration), promo);
    }

    @Transactional
    public ParkingSessionPaymentResponse parkingSessionPayment(ParkingSessionPaymentRequest parkingSessionPaymentRequest) {
        Membership membership = membershipService.findMembershipByVehicleLicenseAndType(parkingSessionPaymentRequest.getVehicleLicenseNumber(), parkingSessionPaymentRequest.getVehicleType());
        Optional<ParkingSession> parkingSession = membership.getParkingSessions().stream().filter(r -> "CHECKED_IN".equals(r.getStatus()) && parkingSessionPaymentRequest.getPlace().equals(r.getPlace())).findFirst();
        if (parkingSession.isEmpty()) {
            throw new ResourceNotFoundException("Parking session is not found");
        }
        parkingSession.get().setCheckOutAt(parkingSessionPaymentRequest.getCheckoutTime());
        parkingSession.get().setDurationMinutes(parkingSessionPaymentRequest.getDurationMinutes());
        parkingSession.get().setStatus("CHECKED_OUT");
        Payment payment = new Payment();
        payment.setParkingSession(parkingSession.get());
        payment.setMethode(parkingSessionPaymentRequest.getPaymentMethode());
        payment.setAmountPaid(parkingSessionPaymentRequest.getAmountPaid());
        payment.setStatus("Paid");
        membership.setStatus("NOT_PARKING");
        Payment result = paymentService.createPayment(payment);
        return ParkingSessionMapper.toParkingSessionPaymentResponse(membership, parkingSession.get(), result);
    }

    public ParkingSessionResponse getSessionByTicketNumberVehicleTypeAndPlace(String ticketNumber, String vehicleType, String place) {
        Optional<ParkingSession> parkingSession = parkingSessionRepository.findFirstByTicketNumberAndPlaceAndStatusOrderByCheckInAtDesc(ticketNumber, place, "CHECKED_IN");
        if (parkingSession.isEmpty()) {
            throw new ResourceNotFoundException("Parking session is not found");
        }
        Membership membership = membershipService.findMembershipByVehicleLicenseAndType(parkingSession.get().getMembership().getVehicleLicenseNumber(), vehicleType);
        MembershipResponse membershipResponse = MembershipMapper.toMembershipResponse(membership);
        Optional<Promo> promo = promoService.getPromo();
        OffsetDateTime timeNow = OffsetDateTime.now();
        long price = ParkingDurationGenerator.GeneratePrice(parkingSession.get().getCheckInAt(), timeNow, parkingSession.get().getSessionPrice(), promo);
        Integer duration = ParkingDurationGenerator.GenerateParkingDuration(parkingSession.get().getCheckInAt(), timeNow);
        return ParkingSessionMapper.toParkingSessionResponse(parkingSession.get(), membershipResponse, Optional.of(timeNow), Optional.of(price), Optional.of(duration), promo);
    }

}
