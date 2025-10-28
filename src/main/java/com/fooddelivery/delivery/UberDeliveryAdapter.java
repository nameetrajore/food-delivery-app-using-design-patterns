package com.fooddelivery.delivery;

public class UberDeliveryAdapter implements DeliveryPartner {
    private UberDeliveryAPI uberAPI;

    public UberDeliveryAdapter() {
        this.uberAPI = new UberDeliveryAPI();
    }

    @Override
    public void assignDelivery(String orderId, String pickupAddress, String deliveryAddress) {
        System.out.println("✓ Using Uber for delivery");
        // Translate our method call to Uber's API
        uberAPI.schedulePickup(orderId, pickupAddress, deliveryAddress);
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        // Translate status check
        return uberAPI.checkStatus(orderId);
    }

    @Override
    public void cancelDelivery(String orderId) {
        // Translate cancellation
        uberAPI.cancelRide(orderId);
    }
}
