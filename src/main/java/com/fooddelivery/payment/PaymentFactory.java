package com.fooddelivery.payment;

public class PaymentFactory {

    public static PaymentProcessor createPaymentProcessor(String paymentType, String paymentDetails) {
        if ("UPI".equals(paymentType)) {
            return new UPIPaymentProcessor(paymentDetails);
        } else if ("WALLET".equals(paymentType)) {
            return new WalletPaymentProcessor(paymentDetails);
        } else if ("CREDIT_CARD".equals(paymentType)) {
            return new CreditCardPaymentProcessor(paymentDetails);
        }

        return null;
    }
}
