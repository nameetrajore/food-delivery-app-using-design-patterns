package com.fooddelivery;

import com.fooddelivery.models.*;
import com.fooddelivery.notifications.*;

public class TestObserver {
    public static void main(String[] args) {
        System.out.println("=== Testing Observer Pattern - Notifications ===\n");

        // Create an order
        Order order = Order.builder("CUST001")
            .setRestaurantId("REST001")
            .setDeliveryAddress("123 Main St")
            .build();

        // Create notification system
        OrderSubject orderSubject = new OrderSubject();

        // Register observers (subscribers)
        orderSubject.addObserver(new CustomerNotifier("John Doe"));
        orderSubject.addObserver(new RestaurantNotifier("Pizza Palace"));
        orderSubject.addObserver(new DeliveryPartnerNotifier("Raj"));

        System.out.println("Order created: " + order.getOrderId());
        System.out.println("\n--- Simulating Order Status Changes ---\n");

        // Simulate status changes
        String oldStatus = "PENDING";
        String newStatus = "PAYMENT_PROCESSED";
        System.out.println(">> Status Update: " + oldStatus + " -> " + newStatus);
        orderSubject.notifyObservers(order, oldStatus, newStatus);

        System.out.println();
        oldStatus = newStatus;
        newStatus = "PREPARING";
        System.out.println(">> Status Update: " + oldStatus + " -> " + newStatus);
        orderSubject.notifyObservers(order, oldStatus, newStatus);

        System.out.println();
        oldStatus = newStatus;
        newStatus = "OUT_FOR_DELIVERY";
        System.out.println(">> Status Update: " + oldStatus + " -> " + newStatus);
        orderSubject.notifyObservers(order, oldStatus, newStatus);

        System.out.println();
        oldStatus = newStatus;
        newStatus = "DELIVERED";
        System.out.println(">> Status Update: " + oldStatus + " -> " + newStatus);
        orderSubject.notifyObservers(order, oldStatus, newStatus);

        System.out.println("\n=== All Observers Notified! ===");
    }
}
