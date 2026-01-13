package com.development.payment_service.dto;

public class CardPaymentDetails extends PaymentDetails {
    String cardNumber;
    String expiryMonth;
    String expiryYear;
    String cvv;
    String cardHolderName;
}
