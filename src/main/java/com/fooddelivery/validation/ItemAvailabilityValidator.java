package com.fooddelivery.validation;

import com.fooddelivery.models.Order;

public class ItemAvailabilityValidator extends OrderValidator {

    @Override
    public boolean validate(Order order) {
        System.out.println("✓ Validating: Item is available...");

        // Simulate check - in real app, check restaurant hours
        boolean isInStock = true; // Assume restaurant is open

        if (!isInStock) {
            System.out.println("✗ Validation Failed: Item is out of stock!");
            return false;
        }

        System.out.println("✓ Item is available");

        if (nextValidator != null) {
            return nextValidator.validate(order);
        }

        return true;
    }
}
