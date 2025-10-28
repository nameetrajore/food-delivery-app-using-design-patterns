package com.fooddelivery.payment;

public class UPIPaymentProcessor implements PaymentProcessor {
    private String phoneNumber;

    public UPIPaymentProcessor(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.println("Payment Processed using UPI! for amount: " + amount);
        return true;
    }

    @Override
    public String getPaymentType() {
        return "UPI";
    }
}
