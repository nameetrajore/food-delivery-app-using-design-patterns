package com.fooddelivery.commands;

import com.fooddelivery.models.Order;

public class CancelOrderCommand implements OrderCommand {
    private Order order;
    private Order.OrderStatus previousStatus;

    public CancelOrderCommand(Order order) {
        this.order = order;
    }

    @Override
    public void execute() {
        previousStatus = order.getStatus();
        order.setStatus(Order.OrderStatus.CANCELLED);
        System.out.println("✓ Order cancelled: " + order.getOrderId());
        System.out.println("  Status: " + order.getStatus());
    }

    @Override
    public void undo() {
        System.out.println("↶ Undoing cancellation: " + order.getOrderId());
        order.setStatus(previousStatus);
        System.out.println("  Status restored to: " + previousStatus);
    }

    @Override
    public String getDescription() {
        return "Cancel Order: " + order.getOrderId();
    }
}
