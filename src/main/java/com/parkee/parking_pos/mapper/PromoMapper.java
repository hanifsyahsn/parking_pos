package com.parkee.parking_pos.mapper;

import com.parkee.parking_pos.dto.response.PromoResponse;
import com.parkee.parking_pos.entity.Promo;

public class PromoMapper {
    public static PromoResponse toPromoResponse(Promo promo) {
        PromoResponse response = new PromoResponse();
        response.setId(promo.getId());
        response.setActive(promo.getActive());
        response.setPromoAmount(promo.getPromoAmount());
        response.setCreatedAt(promo.getCreatedAt());
        response.setUpdatedAt(promo.getUpdatedAt());
        return response;
    }
}
