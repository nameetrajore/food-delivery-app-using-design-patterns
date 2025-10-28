package com.fooddelivery.notifications;

import com.fooddelivery.models.Order;

public class RestaurantNotifier implements OrderObserver {
    private String restaurantName;

    public RestaurantNotifier(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    @Override
    public void onOrderStatusChanged(Order order, String oldStatus, String newStatus) {
        System.out.println("[Restaurant " + restaurantName + "] Order " + order.getOrderId() +
                " status: " + oldStatus + " -> " + newStatus);

        if (newStatus.equals("PENDING")) {
            System.out.println("   🍳 Alert: New order received! Start preparing.");
        } else if (newStatus.equals("PAYMENT_PROCESSED")) {
            System.out.println("   💰 Payment confirmed. Begin cooking!");
        }
    }
}
