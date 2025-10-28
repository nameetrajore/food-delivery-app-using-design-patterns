package com.fooddelivery.models;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Order {

    private String orderId; // Unique identifier (auto-generated UUID)
    private String customerId; // Reference to customer
    private String restaurantId; // Reference to restaurant
    private List<OrderItem> items; // List of ordered items
    private double totalPrice; // Total price (calculated)
    private OrderStatus status; // Order status (enum)
    private String deliveryAddress; // Delivery address for this order
    private String specialInstructions; // Optional special instructions

    private Order(Builder builder) {
        this.orderId = UUID.randomUUID().toString();
        this.customerId = builder.customerId;
        this.restaurantId = builder.restaurantId;
        this.items = builder.items;
        this.totalPrice = 0.0;
        this.status = OrderStatus.PENDING;
        this.deliveryAddress = builder.deliveryAddress;
        this.specialInstructions = builder.specialInstructions;
    }

    public static class OrderItem {
        private MenuItem menuItem;
        private int quantity;

        public OrderItem(MenuItem menuItem, int quantity) {
            this.menuItem = menuItem;
            this.quantity = quantity;
        }

        public MenuItem getMenuItem() {
            return menuItem;
        }

        public int getQuantity() {
            return quantity;
        }

        public double getSubTotal() {
            return menuItem.getBasePrice() * quantity;
        }
    }

    public enum OrderStatus {
        PENDING, // Order created
        VALIDATED, // Passed all validations
        PAYMENT_PROCESSED, // Payment successful
        PREPARING, // Restaurant is preparing food
        OUT_FOR_DELIVERY, // Delivery in progress
        DELIVERED, // Order delivered
        CANCELLED // Order cancelled
    }

    public static class Builder {

        private String customerId; // Reference to customer
        private String restaurantId; // Reference to restaurant
        private List<OrderItem> items; // List of ordered items
        private String deliveryAddress; // Delivery address for this order
        private String specialInstructions; // Optional special instructions

        public Builder(String customerId) {
            this.customerId = customerId;
            this.items = new ArrayList<>();
        }

        public Builder setDeliveryAddress(String deliveryAddress) {
            this.deliveryAddress = deliveryAddress;
            return this;
        }

        public Builder setRestaurantId(String restaurantId) {
            this.restaurantId = restaurantId;
            return this;
        }

        public Builder setSpecialInstructions(String specialInstructions) {
            this.specialInstructions = specialInstructions;
            return this;
        }

        public Order build() {
            return new Order(this);
        }

        public Builder addItem(MenuItem menuItem, int quantity) {
            this.items.add(new OrderItem(menuItem, quantity));
            return this;
        }
    }

    public static Builder builder(String customerId) {
        return new Builder(customerId);
    }

    @Override
    public String toString() {
        return "Order[id=" + orderId + ", customer=" + customerId +
                ", restaurant=" + restaurantId + ", items=" + items.size() +
                ", total=$" + totalPrice + ", status=" + status + "]";
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getRestaurantId() {
        return restaurantId;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public String getSpecialInstructions() {
        return specialInstructions;
    }

    // Setters (only for mutable fields)
    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }
}
