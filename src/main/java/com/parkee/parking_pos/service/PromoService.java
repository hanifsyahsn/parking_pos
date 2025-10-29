package com.parkee.parking_pos.service;

import com.parkee.parking_pos.dto.request.PromoRequest;
import com.parkee.parking_pos.dto.response.PromoResponse;
import com.parkee.parking_pos.entity.Promo;
import com.parkee.parking_pos.mapper.PromoMapper;
import com.parkee.parking_pos.repository.PromoRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PromoService {

    private final PromoRepository promoRepository;

    public PromoService(PromoRepository promoRepository) {
        this.promoRepository = promoRepository;
    }

    public PromoResponse createPromo(PromoRequest promoRequest) {
        Promo promo = new Promo();
        promo.setPromoAmount(promoRequest.getPromoAmount());
        promo.setActive(promoRequest.getActive());
        promo = promoRepository.save(promo);
        return PromoMapper.toPromoResponse(promo);
    }

    public Optional<Promo> getPromo() {
        return promoRepository.findFirstByOrderByCreatedAtDesc();
    }
}
