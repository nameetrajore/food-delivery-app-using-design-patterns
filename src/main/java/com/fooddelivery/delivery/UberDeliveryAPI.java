package com.fooddelivery.delivery;

// Third-party Uber API (we don't control this)
public class UberDeliveryAPI {

    public void schedulePickup(String orderNumber, String fromLocation, String toLocation) {
        System.out.println("  [Uber API] Scheduling pickup for order: " + orderNumber);
        System.out.println("  [Uber API] From: " + fromLocation + " → To: " + toLocation);
    }

    public String checkStatus(String orderNumber) {
        // Simulate status check
        return "En route";
    }

    public void cancelRide(String orderNumber) {
        System.out.println("  [Uber API] Cancelling delivery for order: " + orderNumber);
    }
}
