package com.development.payment_service.service;

import org.springframework.stereotype.Service;

import com.development.payment_service.dto.PaymentRequest;
import com.development.payment_service.repository.TransactionRepository;

@Service
public class PaymentService {

    private final TransactionRepository transactionRepository;

    public PaymentService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public boolean processPayment(PaymentRequest paymentRequest) {
        // Implement payment processing logic here
        // For now, we will just simulate a successful payment
        return true;
    }

    public boolean isDuplicateTransaction(String idempotencyKey) {
        return transactionRepository.existsByIdempotencyKey(idempotencyKey);
    }
}
