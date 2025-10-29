package com.parkee.parking_pos.service;

import com.parkee.parking_pos.dto.request.MembershipRequest;
import com.parkee.parking_pos.dto.response.MembershipResponse;
import com.parkee.parking_pos.dto.response.ParkingSessionResponse;
import com.parkee.parking_pos.entity.Membership;
import com.parkee.parking_pos.entity.ParkingSession;
import com.parkee.parking_pos.exception.InternalServerErrorException;
import com.parkee.parking_pos.exception.InvalidRequestException;
import com.parkee.parking_pos.exception.ResourceAlreadyExistsException;
import com.parkee.parking_pos.exception.ResourceNotFoundException;
import com.parkee.parking_pos.mapper.MembershipMapper;
import com.parkee.parking_pos.mapper.ParkingSessionMapper;
import com.parkee.parking_pos.repository.MembershipRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.Optional;

@Service
public class MembershipService {

    private final MembershipRepository membershipRepository;

    public MembershipService(MembershipRepository membershipRepository) {
        this.membershipRepository = membershipRepository;
    }

    public MembershipResponse createMembership(MembershipRequest membershipRequest) {
        Optional<Membership> existingMembership = membershipRepository.findByVehicleLicenseNumberAndVehicleType(membershipRequest.getVehicleLicenseNumber(), membershipRequest.getVehicleType());
        if (existingMembership.isPresent()) {
            throw new ResourceAlreadyExistsException("Membership with the license number " + membershipRequest.getVehicleLicenseNumber() + " already exists");
        }
        Membership newMembership = MembershipMapper.toMembership(membershipRequest);
        newMembership.setVehicleLicenseNumber(newMembership.getVehicleLicenseNumber().toUpperCase());
        newMembership = membershipRepository.save(newMembership);

        return MembershipMapper.toMembershipResponse(newMembership);
    }

    public MembershipResponse getMembershipByVehicleLicenseAndType(String licenseNumber, String vehicleType) {
        Optional<Membership> membership = membershipRepository.findByVehicleLicenseNumberAndVehicleType(licenseNumber, vehicleType);
        if (membership.isEmpty()) {
            throw new ResourceNotFoundException("Membership is not found");
        }
        return MembershipMapper.toMembershipResponse(membership.get());
    }

    public Membership patchMembershipAfterCreateTicket(Membership membership) {
        int parkingCount = membership.getTotalParking() + 1;
        int updateResult = membershipRepository.updateMembershipAfterCreateTicket(membership.getVehicleLicenseNumber(), "PARKING", parkingCount);
        if (updateResult != 1) {
            throw new InternalServerErrorException("Failed to update membership status");
        }
        membership.setStatus("PARKING");
        membership.setTotalParking(parkingCount);

        return membership;
    }

    public Membership findMembershipByVehicleLicenseAndType(String licenseNumber, String vehicleType) {
        Optional<Membership> membership = membershipRepository.findByVehicleLicenseNumberAndVehicleType(licenseNumber, vehicleType);
        if (membership.isEmpty()) {
            throw new ResourceNotFoundException("Membership is not found");
        }
        return membership.get();
    }

    public void patchMembershipOnParkingSessionPayment(String status, Long id) {
        int membershipPatch = membershipRepository.patchMembershipOnParkingSessionPayment(id, status);
        if (membershipPatch != 1) {
            throw new InternalServerErrorException("Failed to update membership status");
        }
    }
}
