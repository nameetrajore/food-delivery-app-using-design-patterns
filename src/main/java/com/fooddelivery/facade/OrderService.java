package com.fooddelivery.facade;

import com.fooddelivery.models.*;
import com.fooddelivery.payment.*;
import com.fooddelivery.pricing.*;
import com.fooddelivery.notifications.*;
import com.fooddelivery.validation.*;
import com.fooddelivery.delivery.*;
import com.fooddelivery.commands.*;

/**
 * FACADE PATTERN
 *
 * Provides a simplified interface to a complex subsystem.
 * Hides the complexity of validation, payment, pricing, notifications, and delivery.
 *
 * Client only needs to call: orderService.placeOrder(...)
 * Facade orchestrates all the subsystems behind the scenes.
 */
public class OrderService {

    // Subsystems
    private OrderSubject notificationSystem;
    private OrderValidator validationChain;
    private OrderCommandInvoker commandInvoker;

    public OrderService() {
        // Initialize notification system
        notificationSystem = new OrderSubject();

        // Setup validation chain
        OrderValidator restaurantValidator = new RestaurantOpenValidator();
        OrderValidator itemValidator = new ItemAvailabilityValidator();
        OrderValidator paymentValidator = new PaymentValidator();
        OrderValidator deliveryValidator = new DeliveryZoneValidator();

        restaurantValidator.setNextValidator(itemValidator);
        itemValidator.setNextValidator(paymentValidator);
        paymentValidator.setNextValidator(deliveryValidator);

        this.validationChain = restaurantValidator;

        // Initialize command invoker
        this.commandInvoker = new OrderCommandInvoker();
    }

    /**
     * Register observers for order notifications
     */
    public void registerObserver(OrderObserver observer) {
        notificationSystem.addObserver(observer);
    }

    /**
     * FACADE METHOD: Place Order
     * Simplifies the entire order placement process
     */
    public boolean placeOrder(Order order, String paymentType, String paymentDetails) {
        System.out.println("=== ORDER SERVICE: Processing Order ===\n");

        // Step 1: Validate Order
        System.out.println("Step 1: Validating order...");
        boolean isValid = validationChain.validate(order);
        if (!isValid) {
            System.out.println("❌ Order validation failed!\n");
            return false;
        }
        System.out.println("✅ Order validation passed!\n");

        // Step 2: Calculate Price with decorators
        System.out.println("Step 2: Calculating final price...");
        Price orderPrice = new BasePrice(calculateBasePrice(order), "Order Total");
        orderPrice = new TaxDecorator(orderPrice, 10); // 10% tax
        orderPrice = new DeliveryDecorator(orderPrice, 5.0); // $5 delivery fee

        double finalPrice = orderPrice.getPrice();
        order.setTotalPrice(finalPrice);
        System.out.println("  " + orderPrice.getDescription());
        System.out.println("  Final Amount: $" + String.format("%.2f", finalPrice) + "\n");

        // Step 3: Process Payment
        System.out.println("Step 3: Processing payment...");
        PaymentProcessor paymentProcessor = PaymentFactory.createPaymentProcessor(paymentType, paymentDetails);
        if (paymentProcessor == null) {
            System.out.println("❌ Invalid payment method!\n");
            return false;
        }

        boolean paymentSuccess = paymentProcessor.processPayment(finalPrice);
        if (!paymentSuccess) {
            System.out.println("❌ Payment failed!\n");
            return false;
        }
        System.out.println("✅ Payment successful!\n");

        // Step 4: Place order using Command pattern
        System.out.println("Step 4: Placing order...");
        OrderCommand placeCommand = new PlaceOrderCommand(order);
        commandInvoker.executeCommand(placeCommand);

        // Update status to PAYMENT_PROCESSED
        OrderCommand updateCommand = new UpdateOrderStatusCommand(order, Order.OrderStatus.PAYMENT_PROCESSED);
        commandInvoker.executeCommand(updateCommand);
        System.out.println();

        // Step 5: Notify all observers
        System.out.println("Step 5: Sending notifications...");
        notificationSystem.notifyObservers(order, "PENDING", "PAYMENT_PROCESSED");
        System.out.println();

        // Step 6: Assign delivery partner
        System.out.println("Step 6: Assigning delivery partner...");
        DeliveryPartner deliveryPartner = new UberDeliveryAdapter();
        deliveryPartner.assignDelivery(
            order.getOrderId(),
            "Restaurant: " + order.getRestaurantId(),
            order.getDeliveryAddress()
        );
        System.out.println();

        System.out.println("=== ORDER PLACED SUCCESSFULLY ===\n");
        return true;
    }

    /**
     * FACADE METHOD: Cancel Order
     */
    public boolean cancelOrder(Order order) {
        System.out.println("=== ORDER SERVICE: Cancelling Order ===\n");

        OrderCommand cancelCommand = new CancelOrderCommand(order);
        commandInvoker.executeCommand(cancelCommand);

        // Notify observers
        notificationSystem.notifyObservers(order, order.getStatus().toString(), "CANCELLED");

        System.out.println("\n=== ORDER CANCELLED ===\n");
        return true;
    }

    /**
     * FACADE METHOD: Update Order Status
     */
    public void updateOrderStatus(Order order, Order.OrderStatus newStatus) {
        System.out.println("=== ORDER SERVICE: Updating Status ===\n");

        String oldStatus = order.getStatus().toString();
        OrderCommand updateCommand = new UpdateOrderStatusCommand(order, newStatus);
        commandInvoker.executeCommand(updateCommand);

        // Notify observers
        notificationSystem.notifyObservers(order, oldStatus, newStatus.toString());

        System.out.println();
    }

    /**
     * Undo last operation
     */
    public void undoLastOperation() {
        commandInvoker.undoLastCommand();
    }

    /**
     * Helper: Calculate base price from order items
     */
    private double calculateBasePrice(Order order) {
        double total = 0.0;
        for (Order.OrderItem item : order.getItems()) {
            total += item.getSubTotal();
        }
        return total;
    }
}
