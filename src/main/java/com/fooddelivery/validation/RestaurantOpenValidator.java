package com.fooddelivery.validation;

import com.fooddelivery.models.Order;

public class RestaurantOpenValidator extends OrderValidator {

    @Override
    public boolean validate(Order order) {
        System.out.println("✓ Validating: Restaurant is open...");

        // Simulate check - in real app, check restaurant hours
        boolean isOpen = true; // Assume restaurant is open

        if (!isOpen) {
            System.out.println("✗ Validation Failed: Restaurant is closed!");
            return false;
        }

        System.out.println("✓ Restaurant is open");

        // Pass to next validator in chain
        if (nextValidator != null) {
            return nextValidator.validate(order);
        }

        return true;

    }
}
