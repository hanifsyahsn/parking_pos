package com.parkee.parking_pos.repository;

import com.parkee.parking_pos.entity.Membership;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MembershipRepository extends JpaRepository<Membership, Long> {
    Optional<Membership> findByVehicleLicenseNumberAndVehicleType(String licenseNumber, String vehicleType);

    @Modifying
    @Transactional
    @Query("UPDATE Membership v SET v.status = :status, v.totalParking = :totalParking WHERE v.vehicleLicenseNumber = :vehicleLicenseNumber")
    int updateMembershipAfterCreateTicket(
            @Param("vehicleLicenseNumber") String licenseNumber,
            @Param("status") String status,
            @Param("totalParking") int totalParking);

    @Modifying
    @Transactional
    @Query("UPDATE Membership v SET v.status = :status WHERE v.id = :id")
    int patchMembershipOnParkingSessionPayment(
            @Param("id") Long id,
            @Param("status") String status);
}
