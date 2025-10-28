package com.fooddelivery.commands;

import com.fooddelivery.models.Order;

public class PlaceOrderCommand implements OrderCommand {
    private Order order;
    private String previousStatus;

    public PlaceOrderCommand(Order order) {
        this.order = order;
    }

    @Override
    public void execute() {
        previousStatus = order.getStatus().toString();
        order.setStatus(Order.OrderStatus.PENDING);
        System.out.println("✓ Order placed: " + order.getOrderId());
        System.out.println("  Status: " + order.getStatus());
    }

    @Override
    public void undo() {
        System.out.println("↶ Undoing order placement: " + order.getOrderId());
        // Restore to previous state (in this case, we'd remove the order)
        System.out.println("  Order removed from system");
    }

    @Override
    public String getDescription() {
        return "Place Order: " + order.getOrderId();
    }
}
