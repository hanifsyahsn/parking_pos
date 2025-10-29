package com.parkee.parking_pos.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.OffsetDateTime;

public class ParkingSessionResponse {

    @JsonProperty("id")
    private Long id;
    @JsonProperty("membership")
    private MembershipResponse membership;
    @JsonProperty("check_in_at")
    private OffsetDateTime checkInAt;
    @JsonProperty("check_out_at")
    private OffsetDateTime checkOutAt;
    @JsonProperty("duration_minutes")
    private Integer durationMinutes;
    @JsonProperty("status")
    private String status; // CHECKED_IN / CHECKED_OUT
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;
    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;
    @JsonProperty("ticket_number")
    private String ticketNumber;
    @JsonProperty("place")
    private String place;
    @JsonProperty("price")
    private Long price = 0L;
    @JsonProperty("session_price")
    private Long sessionPrice = 0L;
    @JsonProperty("promo_amount")
    private Long promoAmount = 0L;

    public ParkingSessionResponse(
            Long id,
            MembershipResponse membership,
            OffsetDateTime checkInAt,
            OffsetDateTime checkOutAt,
            Integer durationMinutes,
            String status,
            OffsetDateTime createdAt,
            OffsetDateTime updatedAt,
            String ticketNumber,
            String place,
            Long price,
            Long sessionPrice,
            Long promoAmount
    ) {
        this.id = id;
        this.membership = membership;
        this.checkInAt = checkInAt;
        this.checkOutAt = checkOutAt;
        this.durationMinutes = durationMinutes;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.ticketNumber = ticketNumber;
        this.place = place;
        this.price = price;
        this.sessionPrice = sessionPrice;
        this.promoAmount = promoAmount;
    }

    public ParkingSessionResponse() {
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MembershipResponse getMembership() {
        return membership;
    }

    public void setMembership(MembershipResponse membership) {
        this.membership = membership;
    }

    public OffsetDateTime getCheckInAt() {
        return checkInAt;
    }

    public void setCheckInAt(OffsetDateTime checkInAt) {
        this.checkInAt = checkInAt;
    }

    public OffsetDateTime getCheckOutAt() {
        return checkOutAt;
    }

    public void setCheckOutAt(OffsetDateTime checkOutAt) {
        this.checkOutAt = checkOutAt;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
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

    public String getTicketNumber() {
        return ticketNumber;
    }

    public void setTicketNumber(String ticketNumber) {
        this.ticketNumber = ticketNumber;
    }

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public Long getSessionPrice() {
        return sessionPrice;
    }

    public void setSessionPrice(Long sessionPrice) {
        this.sessionPrice = sessionPrice;
    }

    public Long getPromoAmount() {
        return promoAmount;
    }

    public void setPromoAmount(Long promoAmount) {
        this.promoAmount = promoAmount;
    }
}
