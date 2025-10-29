package com.parkee.parking_pos.controller;

import com.parkee.parking_pos.dto.request.VoucherRequest;
import com.parkee.parking_pos.dto.response.VoucherResponse;
import com.parkee.parking_pos.service.VoucherService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/vouchers")
@CrossOrigin()
public class VoucherController {

    private final VoucherService voucherService;

    public VoucherController(VoucherService voucherService){
        this.voucherService = voucherService;
    }

    @PostMapping
    public VoucherResponse createVoucher(@Valid @RequestBody VoucherRequest voucherRequest){
        return voucherService.createVoucher(voucherRequest);
    }

    @GetMapping("/voucher_code/{voucher_code}")
    public VoucherResponse getVoucherByVoucherCode(@PathVariable("voucher_code") String voucherCode){
        return voucherService.getVoucherByVoucherCode(voucherCode);
    }

}
