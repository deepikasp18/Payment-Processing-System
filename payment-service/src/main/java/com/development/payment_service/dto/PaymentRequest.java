package com.development.payment_service.dto;

import com.development.payment_service.constants.PaymentMethod;

import lombok.Data;

@Data
public class PaymentRequest {
    public String orderId;
    public String paymentRequestId;
    public String userId;
    public double amount;
    public String currency;
    public PaymentMethod paymentMethod;
    public PaymentDetails paymentDetails;
    public String purpose;
}
