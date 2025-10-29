package com.parkee.parking_pos.controller;

import com.parkee.parking_pos.dto.request.ParkingSessionPaymentRequest;
import com.parkee.parking_pos.dto.request.ParkingSessionRequest;
import com.parkee.parking_pos.dto.response.MembershipResponse;
import com.parkee.parking_pos.dto.response.ParkingSessionPaymentResponse;
import com.parkee.parking_pos.dto.response.ParkingSessionResponse;
import com.parkee.parking_pos.service.ParkingSessionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController()
@RequestMapping("/parking_sessions")
@CrossOrigin(origins = "http://localhost:3000")
public class ParkingSessionController {

    private final ParkingSessionService parkingSessionService;

    public ParkingSessionController(ParkingSessionService parkingSessionService) {
        this.parkingSessionService = parkingSessionService;
    }

    @PostMapping
    public ParkingSessionResponse createParkingSession(@RequestBody @Valid ParkingSessionRequest parkingSessionRequest) {
        return parkingSessionService.createParkingSession(parkingSessionRequest);
    }

    @GetMapping("/license_number/{license_number}/vehicle_type/{vehicle_type}/place/{place}")
    public ParkingSessionResponse getSessionByLicenseNumberVehicleTypeAndPlace(
            @PathVariable("license_number") String licenseNumber,
            @PathVariable("vehicle_type") String vehicleType,
            @PathVariable("place") String place) {
        return parkingSessionService.getSessionByVehicleLicenseTypeAndPlace(licenseNumber, vehicleType, place);
    }

    @GetMapping("/ticket_number/{ticket_number}/vehicle_type/{vehicle_type}/place/{place}")
    public ParkingSessionResponse getSessionByTicketNumberVehicleTypeAndPlace(
            @PathVariable("ticket_number") String ticketNumber,
            @PathVariable("vehicle_type") String vehicleType,
            @PathVariable("place") String place) {
        return parkingSessionService.getSessionByTicketNumberVehicleTypeAndPlace(ticketNumber, vehicleType, place);
    }

    @PatchMapping
    public ParkingSessionPaymentResponse patchParkingSessionOnPayment(@RequestBody @Valid ParkingSessionPaymentRequest parkingSessionPaymentRequest) {
        return parkingSessionService.parkingSessionPayment(parkingSessionPaymentRequest);
    }
}
