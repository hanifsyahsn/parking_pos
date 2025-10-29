package com.parkee.parking_pos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;

public class PromoRequest {

    @JsonProperty("promo_amount")
    @NotNull(message = "Promo Amount is required")
    private Long promoAmount;

    @JsonProperty("is_active")
    @NotNull(message = "Is Active is required")
    private Boolean isActive;

    public PromoRequest() {}

    public PromoRequest(Long promoAmount, Boolean isActive) {
        this.promoAmount = promoAmount;
        this.isActive = isActive;
    }

    public Long getPromoAmount() {
        return promoAmount;
    }

    public void setPromoAmount(Long promoAmount) {
        this.promoAmount = promoAmount;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }
}
