package com.fooddelivery.notifications;

import com.fooddelivery.models.Order;

public class CustomerNotifier implements OrderObserver {
    private String customerName;

    public CustomerNotifier(String customerName) {
        this.customerName = customerName;
    }

    @Override
    public void onOrderStatusChanged(Order order, String oldStatus, String newStatus) {
        System.out.println("[Customer " + customerName + "] Order " + order.getOrderId() +
                " status changed: " + oldStatus + " -> " + newStatus);

        // Send email, SMS, push notification, etc.
        if (newStatus.equals("OUT_FOR_DELIVERY")) {
            System.out.println("   📧 Email sent: Your order is on the way!");
        } else if (newStatus.equals("DELIVERED")) {
            System.out.println("   📧 Email sent: Your order has been delivered!");
        }
    }
}
