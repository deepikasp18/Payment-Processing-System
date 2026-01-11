package com.development.payment_service.model;

import com.development.payment_service.constants.PaymentMethod;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Transaction {
    @Id
    private Long id;
    private String idempotencyKey;
    private String userId;
    private double amount;
    private String currency;
    private PaymentMethod paymentMethod;
    private String status;
}
