package com.fooddelivery;

import com.fooddelivery.models.*;
import com.fooddelivery.validation.*;

public class TestValidation {
    public static void main(String[] args) {
        System.out.println("=== Testing Chain of Responsibility - Order Validation ===\n");

        // Create an order
        Order order = Order.builder("CUST001")
            .setRestaurantId("REST001")
            .setDeliveryAddress("123 Main St")
            .build();

        // Build the validation chain
        OrderValidator restaurantValidator = new RestaurantOpenValidator();
        OrderValidator itemValidator = new ItemAvailabilityValidator();
        OrderValidator paymentValidator = new PaymentValidator();
        OrderValidator deliveryValidator = new DeliveryZoneValidator();

        // Chain them together
        restaurantValidator.setNextValidator(itemValidator);
        itemValidator.setNextValidator(paymentValidator);
        paymentValidator.setNextValidator(deliveryValidator);

        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("\n--- Running Validation Chain ---\n");

        // Start validation from first validator
        boolean isValid = restaurantValidator.validate(order);

        System.out.println("\n--- Validation Result ---");
        if (isValid) {
            System.out.println("✅ Order is valid! Ready to process.");
        } else {
            System.out.println("❌ Order validation failed!");
        }

        System.out.println("\n=== Chain of Responsibility Complete! ===");
    }
}
