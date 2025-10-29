package com.parkee.parking_pos.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class VoucherRequest {

    @JsonProperty("voucher_code")
    @NotBlank(message = "Voucher Code is required")
    private String voucherCode;

    @JsonProperty("is_active")
    @NotNull(message = "Is Active is required")
    private boolean isActive;

    @JsonProperty("discount_amount")
    @NotNull(message = "Discount Amount is required")
    private Long discountAmount;

    public VoucherRequest() {}

    public VoucherRequest(String voucherCode, boolean isActive, Long discountAmount) {
        this.voucherCode = voucherCode;
        this.isActive = isActive;
        this.discountAmount = discountAmount;
    }

    public String getVoucherCode() {
        return voucherCode;
    }

    public void setVoucherCode(String voucherCode) {
        this.voucherCode = voucherCode;
    }

    public boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(boolean active) {
        isActive = active;
    }

    public Long getDiscountAmount() {
        return discountAmount;
    }

    public void setDiscountAmount(Long discountAmount) {
        this.discountAmount = discountAmount;
    }
}
