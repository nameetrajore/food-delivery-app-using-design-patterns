package com.fooddelivery.validation;

import com.fooddelivery.models.Order;

public class DeliveryZoneValidator extends OrderValidator {

    @Override
    public boolean validate(Order order) {
        System.out.println("✓ Validating: Delivery Location is deliverable...");

        // Simulate check - in real app, check restaurant hours
        boolean isDeliverable = true; // Assume restaurant is open

        if (!isDeliverable) {
            System.out.println("✗ Validation Failed: Item cannot be delivered to this location!");
            return false;
        }

        System.out.println("✓ Item can be delivered to this location!");

        if (nextValidator != null) {
            return nextValidator.validate(order);
        }

        return true;
    }
}
