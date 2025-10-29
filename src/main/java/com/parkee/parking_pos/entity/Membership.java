package com.parkee.parking_pos.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.List;

@Entity
@Table(name = "memberships",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"vehicle_license_number"})
        })
public class Membership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "vehicle_type", nullable = false)
    private String vehicleType;

    @Column(name = "vehicle_license_number", nullable = false)
    private String vehicleLicenseNumber;

    @Column(name = "total_parking", nullable = false)
    private Integer totalParking = 0;

    @Column(name = "parking_type", nullable = false)
    private String parkingType;

    @Column(nullable = false)
    private OffsetDateTime expiration;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    @OneToMany(mappedBy = "membership", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<ParkingSession> parkingSessions;

    @Column(name = "status", nullable = false)
    private String status;

    public Membership() {}

    public Membership(String name, String vehicleType, String vehicleLicenseNumber,
                      String parkingType, OffsetDateTime expiration, Boolean isActive) {
        this.name = name;
        this.vehicleType = vehicleType;
        this.vehicleLicenseNumber = vehicleLicenseNumber;
        this.parkingType = parkingType;
        this.expiration = expiration;
        this.isActive = isActive;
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

    public List<ParkingSession> getParkingSessions() {
        return parkingSessions;
    }

    public void setParkingSessions(List<ParkingSession> parkingSessions) {
        this.parkingSessions = parkingSessions;
    }

    @PrePersist
    protected void onCreate() {
        createdAt = OffsetDateTime.now();
        updatedAt = OffsetDateTime.now();
        status = "NOT_PARKING";
        totalParking = 0;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = OffsetDateTime.now();
    }

    @Override
    public String toString() {
        return "Membership{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", vehicleType='" + vehicleType + '\'' +
                ", vehicleLicenseNumber='" + vehicleLicenseNumber + '\'' +
                ", totalParking=" + totalParking +
                ", parkingType='" + parkingType + '\'' +
                ", expiration=" + expiration +
                ", isActive=" + isActive +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", parkingSessions=" + parkingSessions +
                ", status='" + status + '\'' +
                '}';
    }
}
