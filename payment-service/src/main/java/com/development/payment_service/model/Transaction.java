package com.development.payment_service.model;

import java.time.LocalDateTime;

import com.development.payment_service.constants.PaymentMethod;
import com.development.payment_service.constants.PaymentStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Transaction {
    @Id
    private Long id;
    private Long userId;
    private double amount;
    private String currency;
    private PaymentMethod paymentMethod;
    private String paymentDetails;
    private PaymentStatus status;
    private String purpose;
    private String orderId;
    private String paymentRequestId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
