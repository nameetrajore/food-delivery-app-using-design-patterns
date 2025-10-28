package com.fooddelivery.payment;

public interface PaymentProcessor {
    public boolean processPayment(double amount);

    String getPaymentType();
}
