package com.fooddelivery.notifications;

import com.fooddelivery.models.Order;

public class DeliveryPartnerNotifier implements OrderObserver {
    private String deliveryPartnerName;

    public DeliveryPartnerNotifier(String deliveryPartnerName) {
        this.deliveryPartnerName = deliveryPartnerName;
    }

    @Override
    public void onOrderStatusChanged(Order order, String oldStatus, String newStatus) {
        System.out.println("[Delivery Partner " + deliveryPartnerName + "] Order " + order.getOrderId() +
                " status: " + oldStatus + " -> " + newStatus);

        if (newStatus.equals("OUT_FOR_DELIVERY")) {
            System.out.println("Alert: Order is on the way!");
        } else if (newStatus.equals("DELIVERED")) {
            System.out.println("Order Delivered!");
        }
    }
}
