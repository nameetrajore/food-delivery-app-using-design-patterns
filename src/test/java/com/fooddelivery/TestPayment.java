package com.fooddelivery;

import com.fooddelivery.payment.*;

public class TestPayment {
    public static void main(String[] args) {
        System.out.println("=== Testing Factory + Strategy Patterns ===\n");

        // Test Factory Pattern - creates different payment processors
        PaymentProcessor creditCard = PaymentFactory.createPaymentProcessor("CREDIT_CARD", "1234567890123456");
        PaymentProcessor upi = PaymentFactory.createPaymentProcessor("UPI", "user@upi");
        PaymentProcessor wallet = PaymentFactory.createPaymentProcessor("WALLET", "WALLET123");

        // Test Strategy Pattern - each processes payment differently
        System.out.println("1. Credit Card Payment:");
        boolean success1 = creditCard.processPayment(150.50);
        System.out.println("   Payment Type: " + creditCard.getPaymentType());
        System.out.println("   Success: " + success1 + "\n");

        System.out.println("2. UPI Payment:");
        boolean success2 = upi.processPayment(75.25);
        System.out.println("   Payment Type: " + upi.getPaymentType());
        System.out.println("   Success: " + success2 + "\n");

        System.out.println("3. Wallet Payment:");
        boolean success3 = wallet.processPayment(200.00);
        System.out.println("   Payment Type: " + wallet.getPaymentType());
        System.out.println("   Success: " + success3 + "\n");

        System.out.println("=== All Payments Processed! ===");
    }
}
