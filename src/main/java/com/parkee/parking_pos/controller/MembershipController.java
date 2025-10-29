package com.parkee.parking_pos.controller;

import com.parkee.parking_pos.dto.request.MembershipRequest;
import com.parkee.parking_pos.dto.response.MembershipResponse;
import com.parkee.parking_pos.entity.Membership;
import com.parkee.parking_pos.service.MembershipService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/memberships")
@CrossOrigin(origins = "http://localhost:3000")
public class MembershipController {

    private final MembershipService membershipService;

    public MembershipController(MembershipService membershipService) {
        this.membershipService = membershipService;
    }

    @PostMapping
    public MembershipResponse createMembership(@RequestBody @Valid MembershipRequest membership) {
        return membershipService.createMembership(membership);
    }

    @GetMapping("/license_number/{license_number}/vehicle_type/{vehicle_type}")
    public MembershipResponse getMembership(@PathVariable("license_number") String licenseNumber, @PathVariable("vehicle_type") String vehicleType) {
        return membershipService.getMembershipByVehicleLicenseAndType(licenseNumber, vehicleType);
    }
}
