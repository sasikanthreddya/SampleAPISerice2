package com.rmc.paymentgateway.repository;

import com.rmc.paymentgateway.dto.PaymentResponse;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class PaymentRepository {

    private final Map<String, PaymentResponse> store = new ConcurrentHashMap<>();

    public void save(String transactionId, PaymentResponse response) {
        store.put(transactionId, response);
    }

    public Optional<PaymentResponse> findByTransactionId(String transactionId) {
        return Optional.ofNullable(store.get(transactionId));
    }
}
