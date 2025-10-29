package com.parkee.parking_pos.service;

import com.parkee.parking_pos.dto.request.VoucherRequest;
import com.parkee.parking_pos.dto.response.VoucherResponse;
import com.parkee.parking_pos.entity.Voucher;
import com.parkee.parking_pos.exception.ResourceNotFoundException;
import com.parkee.parking_pos.mapper.VoucherMapper;
import com.parkee.parking_pos.repository.VoucherRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class VoucherService {
    private final VoucherRepository voucherRepository;

    public VoucherService(VoucherRepository voucherRepository) {
        this.voucherRepository = voucherRepository;
    }

    public VoucherResponse createVoucher(VoucherRequest voucherRequest){
        Voucher voucher = new Voucher();
        voucher.setVoucherCode(voucherRequest.getVoucherCode());
        voucher.setActive(voucherRequest.getIsActive());
        voucher.setDiscountAmount(voucherRequest.getDiscountAmount());
        voucher =  voucherRepository.save(voucher);
        return VoucherMapper.toVoucherResponse(voucher);
    }

    public VoucherResponse getVoucherByVoucherCode(String voucherCode){
        Optional<Voucher> voucher = voucherRepository.findFirstByVoucherCode(voucherCode);
        if (voucher.isEmpty()){
            throw new ResourceNotFoundException("Voucher with code " + voucherCode + " not found");
        }
        return VoucherMapper.toVoucherResponse(voucher.get());
    }
}
