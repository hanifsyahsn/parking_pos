package com.parkee.parking_pos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;

public class ParkingSessionPaymentRequest {
    @JsonProperty("slip_number")
    @NotBlank(message = "Slip Number is required")
    private String slipNumber;
    @JsonProperty("vehicle_license_number")
    @NotBlank(message = "Slip Number is required")
    private String vehicleLicenseNumber;
    @JsonProperty("vehicle_type")
    @NotBlank(message = "vehicle_type is required")
    private String vehicleType;
    @JsonProperty("amount_paid")
    @NotNull(message = "Amount Paid is required")
    private Long amountPaid;
    @JsonProperty("checkout_time")
    @NotNull(message = "Checkout is required")
    private OffsetDateTime checkoutTime;
    @JsonProperty("payment_methode")
    @NotBlank(message = "Payment Methode is required")
    private String paymentMethode;
    @JsonProperty("duration_minutes")
    @NotNull(message = "Duration Minutes is required")
    private Integer durationMinutes;
    @JsonProperty("place")
    @NotBlank(message = "place is required")
    private String place;

    public ParkingSessionPaymentRequest(
            String slipNumber,
            String vehicleLicenseNumber,
            String vehicleType,
            Long amountPaid,
            OffsetDateTime checkoutTime,
            String paymentMethode,
            Integer durationMinutes,
            String place
    ) {
        this.slipNumber = slipNumber;
        this.vehicleLicenseNumber = vehicleLicenseNumber;
        this.vehicleType = vehicleType;
        this.amountPaid = amountPaid;
        this.checkoutTime = checkoutTime;
        this.paymentMethode = paymentMethode;
        this.durationMinutes = durationMinutes;
        this.place = place;
    }

    public ParkingSessionPaymentRequest() {}

    public String getSlipNumber() {
        return slipNumber;
    }

    public void setSlipNumber(String slipNumber) {
        this.slipNumber = slipNumber;
    }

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

    public Long getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(Long amountPaid) {
        this.amountPaid = amountPaid;
    }

    public OffsetDateTime getCheckoutTime() {
        return checkoutTime;
    }

    public void setCheckoutTime(OffsetDateTime checkoutTime) {
        this.checkoutTime = checkoutTime;
    }

    public String getPaymentMethode() {
        return paymentMethode;
    }

    public void setPaymentMethode(String paymentMethode) {
        this.paymentMethode = paymentMethode;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }
}
