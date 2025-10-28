package com.fooddelivery;

import com.fooddelivery.models.*;
import com.fooddelivery.commands.*;

public class TestCommand {
    public static void main(String[] args) {
        System.out.println("=== Testing Command Pattern - Order Operations with Undo ===\n");

        // Create an order
        Order order = Order.builder("CUST001")
            .setRestaurantId("REST001")
            .setDeliveryAddress("123 Main St")
            .build();

        // Create command invoker
        OrderCommandInvoker invoker = new OrderCommandInvoker();

        System.out.println("Initial order status: " + order.getStatus());
        System.out.println();

        // Execute commands
        System.out.println("1. Placing order...");
        invoker.executeCommand(new PlaceOrderCommand(order));
        System.out.println();

        System.out.println("2. Updating status to PAYMENT_PROCESSED...");
        invoker.executeCommand(new UpdateOrderStatusCommand(order, Order.OrderStatus.PAYMENT_PROCESSED));
        System.out.println();

        System.out.println("3. Updating status to PREPARING...");
        invoker.executeCommand(new UpdateOrderStatusCommand(order, Order.OrderStatus.PREPARING));
        System.out.println();

        System.out.println("4. Cancelling order...");
        invoker.executeCommand(new CancelOrderCommand(order));
        System.out.println();

        // Show command history
        invoker.showHistory();

        // Undo operations
        System.out.println("--- Undoing Operations ---\n");

        System.out.println("Undo 1:");
        invoker.undoLastCommand();
        System.out.println("Current status: " + order.getStatus());
        System.out.println();

        System.out.println("Undo 2:");
        invoker.undoLastCommand();
        System.out.println("Current status: " + order.getStatus());
        System.out.println();

        System.out.println("Undo 3:");
        invoker.undoLastCommand();
        System.out.println("Current status: " + order.getStatus());
        System.out.println();

        // Show updated history
        invoker.showHistory();

        System.out.println("=== Command Pattern with Undo Complete! ===");
    }
}
