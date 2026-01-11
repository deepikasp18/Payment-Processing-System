package com.development.payment_service.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.development.payment_service.dto.PaymentRequest;
import com.development.payment_service.service.PaymentService;

@RestController("/api/v1/payments")
public class PaymentController {
    
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public String processPayment(@RequestBody PaymentRequest paymentRequest) {
        boolean isDuplicate = paymentService.isDuplicateTransaction("");
        if (isDuplicate) {
            return "Duplicate transaction detected.";
        }

        boolean success = paymentService.processPayment(
            paymentRequest.getUserId(),
            paymentRequest.getAmount(),
            paymentRequest.getCurrency(),
            paymentRequest.getPaymentMethod()
        );

        return success ? "Payment processed successfully." : "Payment processing failed.";
    }
}
