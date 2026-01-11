package com.development.payment_service.dto;

import lombok.Data;

@Data
public class PaymentRequest {
    public String userId;
    public double amount;
    public String currency;
    public String paymentMethod;
}
