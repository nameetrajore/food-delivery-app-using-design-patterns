package com.fooddelivery;

import com.fooddelivery.models.*;
import com.fooddelivery.facade.*;
import com.fooddelivery.notifications.*;

/**
 * MAIN APPLICATION - Demonstrates ALL 11 Design Patterns Working Together!
 *
 * This is what you'll show in your interview to demonstrate understanding
 * of how design patterns work together in a real-world application.
 */
public class FoodDeliveryApp {
    public static void main(String[] args) {
        System.out.println("╔═══════════════════════════════════════════════════════════╗");
        System.out.println("║   FOOD DELIVERY SYSTEM - 11 DESIGN PATTERNS IN ACTION     ║");
        System.out.println("╚═══════════════════════════════════════════════════════════╝\n");

        // Create restaurant and menu items
        Restaurant restaurant = new Restaurant("REST001", "Pizza Palace", "Italian", "123 Main St");

        // PROTOTYPE PATTERN: Clone menu items for daily specials
        MenuItem pizza = new MenuItem("ITEM001", "Margherita Pizza", 12.99, "Main Course", "Classic pizza");
        MenuItem specialPizza = pizza.clone();
        specialPizza.setBasePrice(9.99); // Daily special discount
        System.out.println("🍕 Menu created using PROTOTYPE pattern");
        System.out.println("   Original: " + pizza.getName() + " - $" + pizza.getBasePrice());
        System.out.println("   Special:  " + specialPizza.getName() + " - $" + specialPizza.getBasePrice());
        System.out.println();

        restaurant.addMenuItem(pizza);
        restaurant.addMenuItem(specialPizza);

        // Create customer
        Customer customer = new Customer("CUST001", "John Doe", "john@email.com", "1234567890", "456 Oak Ave");

        // BUILDER PATTERN: Create order with multiple items
        System.out.println("📦 Creating order using BUILDER pattern...");
        Order order = Order.builder("CUST001")
                .setRestaurantId("REST001")
                .addItem(pizza, 2)
                .addItem(specialPizza, 1)
                .setDeliveryAddress("456 Oak Ave")
                .setSpecialInstructions("Extra cheese please!")
                .build();
        System.out.println("   Order created: " + order.getOrderId());
        System.out.println("   Items: " + order.getItems().size());
        System.out.println();

        // FACADE PATTERN: Initialize OrderService (orchestrates all subsystems)
        System.out.println("🎭 Initializing FACADE (OrderService)...");
        OrderService orderService = new OrderService();

        // OBSERVER PATTERN: Register notification observers
        System.out.println("👁  Registering OBSERVERS for notifications...");
        orderService.registerObserver(new CustomerNotifier(customer.getName()));
        orderService.registerObserver(new RestaurantNotifier(restaurant.getName()));
        orderService.registerObserver(new DeliveryPartnerNotifier("Raj"));
        System.out.println("   3 observers registered\n");

        System.out.println("═══════════════════════════════════════════════════════════\n");

        // FACADE orchestrates:
        // - CHAIN OF RESPONSIBILITY: Order validation
        // - DECORATOR: Dynamic pricing
        // - FACTORY + STRATEGY: Payment processing
        // - COMMAND: Order operations
        // - OBSERVER: Notifications
        // - ADAPTER: Delivery partner integration
        System.out.println("🚀 Placing order through FACADE...\n");
        boolean success = orderService.placeOrder(order, "CREDIT_CARD", "1234567890123456");

        if (success) {
            System.out.println("═══════════════════════════════════════════════════════════\n");
            System.out.println("📊 SUMMARY OF PATTERNS USED:");
            System.out.println("   1.  ✓ Prototype      - Cloned menu item for special");
            System.out.println("   2.  ✓ Builder        - Built order with multiple items");
            System.out.println("   3.  ✓ Singleton      - Database connection (used internally)");
            System.out.println("   4.  ✓ Factory        - Created payment processor");
            System.out.println("   5.  ✓ Strategy       - Payment method strategy");
            System.out.println("   6.  ✓ Decorator      - Added tax and delivery fee");
            System.out.println("   7.  ✓ Observer       - Notified all stakeholders");
            System.out.println("   8.  ✓ Chain of Resp. - Validated order through chain");
            System.out.println("   9.  ✓ Command        - Executed order commands");
            System.out.println("   10. ✓ Adapter        - Integrated delivery partner");
            System.out.println("   11. ✓ Facade         - Orchestrated everything!\n");

            // Demonstrate command undo
            System.out.println("═══════════════════════════════════════════════════════════\n");
            System.out.println("🔄 Demonstrating COMMAND pattern undo...\n");
            System.out.println("Current status: " + order.getStatus());
            orderService.undoLastOperation();
            System.out.println("After undo: " + order.getStatus());
            System.out.println();

            // Update order status
            System.out.println("═══════════════════════════════════════════════════════════\n");
            orderService.updateOrderStatus(order, Order.OrderStatus.OUT_FOR_DELIVERY);
        }

        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                  🎉 ALL PATTERNS DEMONSTRATED! 🎉        ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }
}
