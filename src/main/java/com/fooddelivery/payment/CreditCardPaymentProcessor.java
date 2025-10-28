package com.fooddelivery.payment;

public class CreditCardPaymentProcessor implements PaymentProcessor {
    private String creditCardNumber;

    public CreditCardPaymentProcessor(String creditCardNumber) {
        this.creditCardNumber = creditCardNumber;
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.println("Payment Processed using Credit Card! for amount: " + amount);
        return true;
    }

    @Override
    public String getPaymentType() {
        return "CREDIT_CARD";
    }
}
