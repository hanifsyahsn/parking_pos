package com.parkee.parking_pos.mapper;

import com.parkee.parking_pos.dto.request.MembershipRequest;
import com.parkee.parking_pos.dto.response.MembershipResponse;
import com.parkee.parking_pos.entity.Membership;

public class MembershipMapper {

    private MembershipMapper() {
    }

    public static MembershipResponse toMembershipResponse(Membership membership) {

        if (membership == null) {
            return null;
        }

        MembershipResponse membershipResponse = new MembershipResponse();
        membershipResponse.setId(membership.getId());
        membershipResponse.setName(membership.getName());
        membershipResponse.setVehicleLicenseNumber(membership.getVehicleLicenseNumber());
        membershipResponse.setVehicleType(membership.getVehicleType());
        membershipResponse.setTotalParking(membership.getTotalParking());
        membershipResponse.setParkingType(membership.getParkingType());
        membershipResponse.setExpiration(membership.getExpiration());
        membershipResponse.setIsActive(membership.getIsActive());
        membershipResponse.setCreatedAt(membership.getCreatedAt());
        membershipResponse.setUpdatedAt(membership.getUpdatedAt());
        membershipResponse.setStatus(membership.getStatus());
        return membershipResponse;
    }

    public static Membership toMembership(MembershipRequest membershipRequest) {

        if (membershipRequest == null) {
            return null;
        }

        Membership membership = new Membership();
        membership.setName(membershipRequest.getName());
        membership.setVehicleLicenseNumber(membershipRequest.getVehicleLicenseNumber());
        membership.setVehicleType(membershipRequest.getVehicleType());
        membership.setParkingType(membershipRequest.getParkingType());
        membership.setExpiration(membershipRequest.getExpiration());
        membership.setIsActive(membershipRequest.getIsActive());
        return membership;
    }

    public static Membership toMembership(MembershipResponse membershipResponse) {

        if (membershipResponse == null) {
            return null;
        }

        Membership membership = new Membership();
        membership.setId(membershipResponse.getId());
        membership.setName(membershipResponse.getName());
        membership.setVehicleType(membershipResponse.getVehicleType());
        membership.setVehicleLicenseNumber(membershipResponse.getVehicleLicenseNumber());
        membership.setTotalParking(membershipResponse.getTotalParking());
        membership.setParkingType(membershipResponse.getParkingType());
        membership.setExpiration(membershipResponse.getExpiration());
        membership.setIsActive(membershipResponse.getIsActive());
        membership.setCreatedAt(membershipResponse.getCreatedAt());
        membership.setUpdatedAt(membershipResponse.getUpdatedAt());
        return membership;
    }
}
