package com.fooddelivery;

import com.fooddelivery.delivery.*;

public class TestAdapter {
    public static void main(String[] args) {
        System.out.println("=== Testing Adapter Pattern - Third-Party Delivery APIs ===\n");

        String orderId = "ORD12345";
        String pickupAddress = "123 Restaurant St";
        String deliveryAddress = "456 Customer Ave";

        // Test Uber Adapter
        System.out.println("--- Test 1: Uber Delivery ---");
        DeliveryPartner uberPartner = new UberDeliveryAdapter();
        uberPartner.assignDelivery(orderId, pickupAddress, deliveryAddress);
        String status = uberPartner.getDeliveryStatus(orderId);
        System.out.println("  Status: " + status);
        System.out.println();

        // Test DoorDash Adapter
        System.out.println("--- Test 2: DoorDash Delivery ---");
        DeliveryPartner doorDashPartner = new DoorDashAdapter();
        doorDashPartner.assignDelivery(orderId, pickupAddress, deliveryAddress);
        status = doorDashPartner.getDeliveryStatus(orderId);
        System.out.println("  Status: " + status);
        System.out.println();

        // Test Cancellation
        System.out.println("--- Test 3: Cancel Deliveries ---");
        System.out.println("Cancelling Uber:");
        uberPartner.cancelDelivery(orderId);
        System.out.println();
        System.out.println("Cancelling DoorDash:");
        doorDashPartner.cancelDelivery(orderId);

        System.out.println("\n=== Adapter Pattern Complete! ===");
        System.out.println("✓ Both third-party APIs work through the same interface!");
    }
}
