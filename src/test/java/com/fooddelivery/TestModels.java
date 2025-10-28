package com.fooddelivery;

import com.fooddelivery.models.*;

public class TestModels {
    public static void main(String[] args) {
        System.out.println("=== Testing Food Delivery Models ===\n");

        // Test MenuItem
        MenuItem pizza = new MenuItem("ITEM001", "Margherita Pizza", 12.99, "Main Course", "Classic pizza");
        System.out.println("1. MenuItem created: " + pizza);

        // Test Prototype Pattern - Clone MenuItem
        MenuItem specialPizza = pizza.clone();
        specialPizza.setBasePrice(9.99);
        System.out.println("2. Cloned MenuItem: " + specialPizza);
        System.out.println("   Original unchanged: " + pizza);

        // Test Restaurant
        Restaurant restaurant = new Restaurant("REST001", "Pizza Palace", "Italian", "123 Main St");
        restaurant.addMenuItem(pizza);
        restaurant.addMenuItem(specialPizza);
        System.out.println("\n3. Restaurant created: " + restaurant);
        System.out.println("   Menu items: " + restaurant.getMenu().size());

        // Test Customer
        Customer customer = new Customer("CUST001", "John Doe", "john@email.com", "1234567890", "456 Oak Ave");
        System.out.println("\n4. Customer created: " + customer);

        // Test Builder Pattern - Create Order
        Order order = Order.builder("CUST001")
            .setRestaurantId("REST001")
            .addItem(pizza, 2)
            .addItem(specialPizza, 1)
            .setDeliveryAddress("456 Oak Ave")
            .setSpecialInstructions("Extra cheese please!")
            .build();

        System.out.println("\n5. Order created using Builder: " + order);
        System.out.println("   Order ID: " + order.getOrderId());
        System.out.println("   Items count: " + order.getItems().size());
        System.out.println("   Status: " + order.getStatus());

        System.out.println("\n=== All Models Working! ===");
    }
}
