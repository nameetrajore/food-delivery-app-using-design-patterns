package com.fooddelivery.delivery;

// Third-party DoorDash API (we don't control this)
public class DoorDashAPI {

    public void createDeliveryRequest(String orderRef, String origin, String destination) {
        System.out.println("  [DoorDash API] Creating delivery request: " + orderRef);
        System.out.println("  [DoorDash API] Route: " + origin + " → " + destination);
    }

    public String getOrderStatus(String orderRef) {
        // Simulate status check
        return "In progress";
    }

    public void abortDelivery(String orderRef) {
        System.out.println("  [DoorDash API] Aborting delivery: " + orderRef);
    }
}
