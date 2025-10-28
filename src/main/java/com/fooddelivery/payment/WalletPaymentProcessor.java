package com.fooddelivery.payment;

public class WalletPaymentProcessor implements PaymentProcessor {

    private String walletId;

    public WalletPaymentProcessor(String walletId) {
        this.walletId = walletId;
    }

    @Override
    public boolean processPayment(double amount) {
        System.out.println("Payment Processed using Wallet! for amount: " + amount);
        return true;
    }

    @Override
    public String getPaymentType() {
        return "WALLET";
    }
}
