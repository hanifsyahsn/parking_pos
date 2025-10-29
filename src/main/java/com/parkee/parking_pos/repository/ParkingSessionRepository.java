package com.parkee.parking_pos.repository;

import com.parkee.parking_pos.entity.ParkingSession;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.Optional;

@Repository
public interface ParkingSessionRepository extends JpaRepository<ParkingSession, Long> {

    Optional<ParkingSession> findFirstByTicketNumberAndPlaceAndStatusOrderByCheckInAtDesc(String ticketNumber, String place, String status);

//    @Modifying(flushAutomatically = true, clearAutomatically = true)
//    @Transactional
//    @Query("UPDATE ParkingSession v " +
//            "SET " +
//            "v.checkOutAt = :checkOutAt, " +
//            "v.durationMinutes = :durationMinutes, " +
//            "v.status = :status " +
//            "WHERE " +
//            "v.id = :id")
//    int patchParkingSessionOnPayment(
//            @Param("id") Long id,
//            @Param("checkOutAt") OffsetDateTime checkOutAt,
//            @Param("durationMinutes") Integer durationMinutes,
//            @Param("status") String status);
}
