package com.parkee.parking_pos.util;

import com.parkee.parking_pos.entity.ParkingSession;
import com.parkee.parking_pos.entity.Promo;

import java.time.OffsetDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

public class ParkingDurationGenerator {
    public static Integer GenerateParkingDuration(OffsetDateTime startDate, OffsetDateTime endDate) {
        long minutes = ChronoUnit.MINUTES.between(startDate, endDate);
        return (int) minutes;
    }
    public static long GeneratePrice(OffsetDateTime startDate, OffsetDateTime endDate, Long sessionPrice, Optional<Promo> promo) {
        long hours = ChronoUnit.HOURS.between(startDate, endDate);
        if (promo.isPresent()) {
            sessionPrice = sessionPrice - promo.get().getPromoAmount();
        }
        return  (hours + 1) * sessionPrice;
    }
}
