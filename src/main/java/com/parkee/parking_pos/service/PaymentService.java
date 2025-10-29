package com.parkee.parking_pos.service;

import com.parkee.parking_pos.entity.ParkingSession;
import com.parkee.parking_pos.entity.Payment;
import com.parkee.parking_pos.exception.InternalServerErrorException;
import com.parkee.parking_pos.repository.PaymentRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public Payment createPayment(Payment payment) {
        return paymentRepository.save(payment);
    }
}
