package com.fooddelivery.commands;

import com.fooddelivery.models.Order;

public class UpdateOrderStatusCommand implements OrderCommand {
    private Order order;
    private Order.OrderStatus newStatus;
    private Order.OrderStatus previousStatus;

    public UpdateOrderStatusCommand(Order order, Order.OrderStatus newStatus) {
        this.order = order;
        this.newStatus = newStatus;
    }

    @Override
    public void execute() {
        previousStatus = order.getStatus();
        order.setStatus(newStatus);
        System.out.println("✓ Order status updated: " + order.getOrderId());
        System.out.println("  Old Status: " + previousStatus);
        System.out.println("  New Status: " + newStatus);
    }

    @Override
    public void undo() {
        System.out.println("↶ Reverting order status: " + order.getOrderId());
        order.setStatus(previousStatus);
        System.out.println("  Updated Status: " + previousStatus);
    }

    @Override
    public String getDescription() {
        return "Update Status: " + order.getOrderId() + " to " + newStatus;
    }
}
