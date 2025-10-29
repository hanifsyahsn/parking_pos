package com.parkee.parking_pos.mapper;

import com.parkee.parking_pos.dto.response.VoucherResponse;
import com.parkee.parking_pos.entity.Voucher;

public class VoucherMapper {
    public static VoucherResponse toVoucherResponse(Voucher voucher) {
        VoucherResponse voucherResponse = new VoucherResponse();
        voucherResponse.setId(voucher.getId());
        voucherResponse.setVoucherCode(voucher.getVoucherCode());
        voucherResponse.setIsActive(voucher.isActive());
        voucherResponse.setCreatedAt(voucher.getCreatedAt());
        voucherResponse.setUpdatedAt(voucher.getUpdatedAt());
        voucherResponse.setDiscountAmount(voucher.getDiscountAmount());
        return voucherResponse;
    }
}
