package com.fooddelivery.delivery;

public interface DeliveryPartner {
    void assignDelivery(String orderId, String pickupAddress, String deliveryAddress);
    String getDeliveryStatus(String orderId);
    void cancelDelivery(String orderId);
}
