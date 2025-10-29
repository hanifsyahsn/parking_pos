package com.parkee.parking_pos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;

public class ParkingSessionPaymentResponse {
    @JsonProperty("vehicle_license_number")
    @NotBlank(message = "Vehicle License Number is required")
    private String vehicleLicenseNumber;
    @JsonProperty("vehicle_type")
    @NotBlank(message = "Vehicle Type is required")
    private String vehicleType;
    @JsonProperty("check_in_time")
    @NotNull(message = "Check In Time is required")
    private OffsetDateTime checkInTime;
    @JsonProperty("check_out_time")
    @NotNull(message = "Check Out Time is required")
    private OffsetDateTime checkOutTime;
    @JsonProperty("amount_paid")
    @NotNull(message = "Amount Paid is required")
    private Long amountPaid;

    public ParkingSessionPaymentResponse(String vehicleLicenseNumber, String vehicleType, OffsetDateTime checkInTime, OffsetDateTime checkOutTime, Long amountPaid) {
        this.vehicleLicenseNumber = vehicleLicenseNumber;
        this.vehicleType = vehicleType;
        this.checkInTime = checkInTime;
        this.checkOutTime = checkOutTime;
        this.amountPaid = amountPaid;
    }

    public ParkingSessionPaymentResponse() {}

    public String getVehicleLicenseNumber() {
        return vehicleLicenseNumber;
    }

    public void setVehicleLicenseNumber(String vehicleLicenseNumber) {
        this.vehicleLicenseNumber = vehicleLicenseNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public OffsetDateTime getCheckInTime() {
        return checkInTime;
    }

    public void setCheckInTime(OffsetDateTime checkInTime) {
        this.checkInTime = checkInTime;
    }

    public OffsetDateTime getCheckOutTime() {
        return checkOutTime;
    }

    public void setCheckOutTime(OffsetDateTime checkOutTime) {
        this.checkOutTime = checkOutTime;
    }

    public Long getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(Long amountPaid) {
        this.amountPaid = amountPaid;
    }
}
