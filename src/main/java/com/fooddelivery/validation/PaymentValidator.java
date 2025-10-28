package com.fooddelivery.validation;

import com.fooddelivery.models.Order;

public class PaymentValidator extends OrderValidator {

    @Override
    public boolean validate(Order order) {
        System.out.println("✓ Validating: Payment details...");

        boolean paymentValid = true; // Assume restaurant is open
        if (!paymentValid) {
            System.out.println("✗ Validation Failed: Invalid payment method!");
            return false;
        }

        System.out.println("✓ Payment details are valid");

        // Pass to next validator
        if (nextValidator != null) {
            return nextValidator.validate(order);
        }

        return true;
    }
}
