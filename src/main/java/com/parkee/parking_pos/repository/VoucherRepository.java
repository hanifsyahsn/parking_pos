package com.parkee.parking_pos.repository;

import com.parkee.parking_pos.entity.Voucher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VoucherRepository extends JpaRepository<Voucher, Long> {
    Optional<Voucher> findFirstByVoucherCode(String voucherCode);
}
