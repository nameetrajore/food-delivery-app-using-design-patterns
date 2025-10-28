package com.fooddelivery.notifications;

import com.fooddelivery.models.Order;

public interface OrderObserver {
    void onOrderStatusChanged(Order order, String oldStatus, String newStatus);
}
