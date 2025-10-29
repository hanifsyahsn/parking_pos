package com.parkee.parking_pos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.parkee.parking_pos.entity.ParkingSession;
import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.List;

public class MembershipResponse {
    @JsonProperty("id")
    private Long id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("vehicle_type")
    private String vehicleType;
    @JsonProperty("vehicle_license_number")
    private String vehicleLicenseNumber;
    @JsonProperty("total_parking")
    private Integer totalParking = 0;
    @JsonProperty("parking_type")
    private String parkingType;
    @JsonProperty("expiration")
    private OffsetDateTime expiration;
    @JsonProperty("is_active")
    private Boolean isActive;
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;
    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;
    @JsonProperty("status")
    private String status;

    public MembershipResponse(Long id, String name, String vehicleType, String vehicleLicenseNumber, Integer totalParking, String parkingType, OffsetDateTime expiration, Boolean isActive, OffsetDateTime createdAt, OffsetDateTime updatedAt, String status) {
        this.id = id;
        this.name = name;
        this.vehicleType = vehicleType;
        this.vehicleLicenseNumber = vehicleLicenseNumber;
        this.totalParking = totalParking;
        this.parkingType = parkingType;
        this.expiration = expiration;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public MembershipResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Integer getTotalParking() {
        return totalParking;
    }

    public void setTotalParking(Integer totalParking) {
        this.totalParking = totalParking;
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

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean active) {
        isActive = active;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public OffsetDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(OffsetDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
