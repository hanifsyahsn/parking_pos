package com.parkee.parking_pos.mapper;

import com.parkee.parking_pos.dto.response.MembershipResponse;
import com.parkee.parking_pos.dto.response.ParkingSessionPaymentResponse;
import com.parkee.parking_pos.dto.response.ParkingSessionResponse;
import com.parkee.parking_pos.entity.Membership;
import com.parkee.parking_pos.entity.ParkingSession;
import com.parkee.parking_pos.entity.Payment;
import com.parkee.parking_pos.entity.Promo;

import java.time.OffsetDateTime;
import java.util.Optional;

public class ParkingSessionMapper {
    private ParkingSessionMapper() {}

    public static ParkingSessionResponse toParkingSessionResponse(
            ParkingSession result,
            MembershipResponse membershipResponse,
            Optional<OffsetDateTime> checkoutDateTime,
            Optional<Long> price,
            Optional<Integer> duration,
            Optional<Promo> promo
    ) {
        ParkingSessionResponse response = new ParkingSessionResponse();
        response.setId(result.getId());
        response.setMembership(membershipResponse);
        response.setCheckInAt(result.getCheckInAt());
        response.setCheckOutAt(result.getCheckOutAt());
        response.setDurationMinutes(result.getDurationMinutes());
        response.setStatus(result.getStatus());
        response.setCreatedAt(result.getCreatedAt());
        response.setUpdatedAt(result.getUpdatedAt());
        response.setTicketNumber(result.getTicketNumber());
        response.setPlace(result.getPlace());
        response.setSessionPrice(result.getSessionPrice());
        checkoutDateTime.ifPresent(response::setCheckOutAt);
        price.ifPresent(response::setPrice);
        duration.ifPresent(response::setDurationMinutes);
        promo.ifPresent(value -> response.setPromoAmount(value.getPromoAmount()));
        return response;
    }

    public static ParkingSessionPaymentResponse toParkingSessionPaymentResponse(Membership membership, ParkingSession parkingSession, Payment payment) {
        ParkingSessionPaymentResponse response = new ParkingSessionPaymentResponse();
        response.setVehicleLicenseNumber(membership.getVehicleLicenseNumber());
        response.setVehicleType(membership.getVehicleType());
        response.setAmountPaid(payment.getAmountPaid());
        response.setCheckInTime(parkingSession.getCheckInAt());
        response.setCheckOutTime(parkingSession.getCheckOutAt());
        return response;
    }
}
