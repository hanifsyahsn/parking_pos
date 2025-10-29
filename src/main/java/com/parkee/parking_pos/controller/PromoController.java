package com.parkee.parking_pos.controller;

import com.parkee.parking_pos.dto.request.PromoRequest;
import com.parkee.parking_pos.dto.response.PromoResponse;
import com.parkee.parking_pos.service.PromoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/promo")
public class PromoController {

    private final PromoService promoService;

    public PromoController(PromoService promoService) {
        this.promoService = promoService;
    }

    @PostMapping
    public PromoResponse createPromo(@RequestBody @Valid PromoRequest promoRequest) {
        return promoService.createPromo(promoRequest);
    }

}
