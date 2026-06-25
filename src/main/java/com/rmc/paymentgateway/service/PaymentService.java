package com.rmc.paymentgateway.service;

import com.rmc.paymentgateway.dto.PaymentRequest;
import com.rmc.paymentgateway.dto.PaymentResponse;
import com.rmc.paymentgateway.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public PaymentResponse processPayment(PaymentRequest request) {
        String paymentRef = "PAY" + UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();

        PaymentResponse response = new PaymentResponse(
                request.getTransactionId(),
                paymentRef,
                "SUCCESS",
                "Payment processed successfully",
                request.getAmount()
        );

        paymentRepository.save(request.getTransactionId(), response);
        return response;
    }

    public Optional<PaymentResponse> getByTransactionId(String transactionId) {
        return paymentRepository.findByTransactionId(transactionId);
    }
}
