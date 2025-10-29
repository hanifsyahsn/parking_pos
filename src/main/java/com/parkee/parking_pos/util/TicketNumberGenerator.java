package com.parkee.parking_pos.util;

import java.time.OffsetDateTime;

public class TicketNumberGenerator {
    public static String generateTicketNumber(String vehicleType, String licenseNumber, OffsetDateTime date) {
        StringBuilder ticketNumber = new StringBuilder();

        int day = date.getDayOfMonth();
        int month = date.getMonthValue();
        int year = date.getYear();

        int prefix = switch (vehicleType.toLowerCase()) {
            case "motorcycle" -> 1;
            case "car" -> 2;
            default -> throw new IllegalArgumentException("Invalid vehicle type");
        };

        ticketNumber.append(prefix);
        ticketNumber.append(licenseNumber);
        ticketNumber.append(day);
        ticketNumber.append(month);
        ticketNumber.append(year);

        return ticketNumber.toString();
    }
}
