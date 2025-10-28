package com.fooddelivery.delivery;

public class DoorDashAdapter implements DeliveryPartner {
    private DoorDashAPI doorDashAPI;

    public DoorDashAdapter() {
        this.doorDashAPI = new DoorDashAPI();
    }

    @Override
    public void assignDelivery(String orderId, String pickupAddress, String deliveryAddress) {
        System.out.println("✓ Using DoorDash for delivery");
        // Translate our method call to DoorDash's API
        doorDashAPI.createDeliveryRequest(orderId, pickupAddress, deliveryAddress);
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        // Translate status check
        return doorDashAPI.getOrderStatus(orderId);
    }

    @Override
    public void cancelDelivery(String orderId) {
        // Translate cancellation
        doorDashAPI.abortDelivery(orderId);
    }
}
