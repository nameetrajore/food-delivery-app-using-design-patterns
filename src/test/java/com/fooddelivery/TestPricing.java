package com.fooddelivery;

import com.fooddelivery.pricing.*;

public class TestPricing {
    public static void main(String[] args) {
        System.out.println("=== Testing Decorator Pattern - Dynamic Pricing ===\n");

        // Start with base price
        Price orderPrice = new BasePrice(100.0, "Order Total");
        System.out.println("1. " + orderPrice.getDescription() + ": $" + orderPrice.getPrice());

        // Add tax (10%)
        orderPrice = new TaxDecorator(orderPrice, 10);
        System.out.println("2. " + orderPrice.getDescription() + ": $" + orderPrice.getPrice());

        // Add delivery fee
        orderPrice = new DeliveryDecorator(orderPrice, 5.0);
        System.out.println("3. " + orderPrice.getDescription() + ": $" + orderPrice.getPrice());

        // Apply discount (15%)
        orderPrice = new DiscountDecorator(orderPrice, 15);
        System.out.println("4. " + orderPrice.getDescription() + ": $" + orderPrice.getPrice());

        System.out.println("\n=== Final Price: $" + String.format("%.2f", orderPrice.getPrice()) + " ===");

        // Another example - different order
        System.out.println("\n--- Another Order ---");
        Price order2 = new BasePrice(50.0, "Small Order");
        order2 = new TaxDecorator(order2, 5);
        order2 = new DiscountDecorator(order2, 20);
        System.out.println(order2.getDescription() + ": $" + String.format("%.2f", order2.getPrice()));
    }
}
