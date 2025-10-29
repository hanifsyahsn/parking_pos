package com.parkee.parking_pos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ParkingSessionRequest {

    @JsonProperty("vehicle_license_number")
    @NotBlank(message = "Vehicle License Number is required")
    private String vehicleLicenseNumber;

    @JsonProperty("vehicle_type")
    @NotBlank(message = "Vehicle Type is required")
    private String vehicleType;

    @JsonProperty("place")
    @NotBlank(message = "Place is required")
    private String place;

    @JsonProperty("session_price")
    @NotNull(message = "Session Price is required")
    private Long sessionPrice;

    public ParkingSessionRequest() {
    }

    public ParkingSessionRequest(String vehicleLicenseNumber, String vehicleType, String place, Long sessionPrice) {
        this.vehicleLicenseNumber = vehicleLicenseNumber;
        this.vehicleType = vehicleType;
        this.place = place;
        this.sessionPrice = sessionPrice;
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

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    public Long getSessionPrice() {
        return sessionPrice;
    }

    public void setSessionPrice(Long sessionPrice) {
        this.sessionPrice = sessionPrice;
    }
}
