package com.parkee.parking_pos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.OffsetDateTime;

public class MembershipRequest {
    @JsonProperty("name")
    @NotBlank(message = "Name is required")
    private String name;
    @NotBlank(message = "Vehicle Type is required")
    @JsonProperty("vehicle_type")
    private String vehicleType;
    @JsonProperty("vehicle_license_number")
    @NotBlank(message = "Vehicle license number cannot be blank")
    @Pattern(regexp = "^[A-Z0-9]+$", message = "Vehicle license number must contain only uppercase letters and digits")
    private String vehicleLicenseNumber;
    @JsonProperty("parking_type")
    @NotBlank(message = "Parking type is required")
    private String parkingType;
    @JsonProperty("expiration")
    @NotNull(message = "Expiration is required")
    private OffsetDateTime expiration;
    @JsonProperty("is_active")
    @NotNull(message = "Is Active is required")
    private boolean isActive;

    public MembershipRequest() {
    }

    public MembershipRequest(String name, String vehicleType, String vehicleLicenseNumber, String parkingType, OffsetDateTime expiration, boolean isActive) {
        this.name = name;
        this.vehicleType = vehicleType;
        this.vehicleLicenseNumber = vehicleLicenseNumber;
        this.parkingType = parkingType;
        this.expiration = expiration;
        this.isActive = isActive;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getVehicleLicenseNumber() {
        return vehicleLicenseNumber;
    }

    public void setVehicleLicenseNumber(String vehicleLicenseNumber) {
        this.vehicleLicenseNumber = vehicleLicenseNumber;
    }

    public String getParkingType() {
        return parkingType;
    }

    public void setParkingType(String parkingType) {
        this.parkingType = parkingType;
    }

    public OffsetDateTime getExpiration() {
        return expiration;
    }

    public void setExpiration(OffsetDateTime expiration) {
        this.expiration = expiration;
    }

    public boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(boolean active) {
        isActive = active;
    }


}
