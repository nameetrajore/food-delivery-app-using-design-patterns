# Model Specifications - Food Delivery System

## 1. MenuItem.java
**Location:** `src/main/java/com/fooddelivery/models/MenuItem.java`

**Purpose:** Represents a food item in a restaurant's menu. Uses Prototype pattern for cloning.

### Fields:
```java
private String id;              // Unique identifier (e.g., "ITEM001")
private String name;            // Item name (e.g., "Margherita Pizza")
private double basePrice;       // Base price (e.g., 12.99)
private String category;        // Category (e.g., "Main Course", "Appetizer", "Dessert")
private boolean available;      // Is item available? (default: true)
private String description;     // Item description
```

### Methods:
- **Constructor:** `MenuItem(String id, String name, double basePrice, String category, String description)`
  - Set available = true by default
- **clone():** Override from Cloneable - creates a copy of the item
- **Getters:** All fields
- **Setters:** basePrice, available
- **toString():** Format: "MenuItem[id=X, name=Y, price=$Z, available=true/false]"

### Important:
- Class must implement `Cloneable`
- Clone method needed for Prototype pattern (creating daily specials from templates)

---

## 2. Restaurant.java
**Location:** `src/main/java/com/fooddelivery/models/Restaurant.java`

**Purpose:** Represents a restaurant in the system.

### Fields:
```java
private String id;              // Unique identifier
private String name;            // Restaurant name (e.g., "Pizza Palace")
private String cuisine;         // Cuisine type (e.g., "Italian", "Chinese")
private boolean isOpen;         // Is restaurant open? (default: true)
private List<MenuItem> menu;    // List of menu items
private String location;        // Address/location
```

### Methods:
- **Constructor:** `Restaurant(String id, String name, String cuisine, String location)`
  - Initialize menu as empty ArrayList
  - Set isOpen = true by default
- **addMenuItem(MenuItem item):** Add item to menu
- **findMenuItem(String itemId):** Find and return menu item by ID (return null if not found)
- **Getters:** All fields
- **Setters:** isOpen
- **toString():** Format: "Restaurant[id=X, name=Y, cuisine=Z, open=true/false]"

---

## 3. Customer.java
**Location:** `src/main/java/com/fooddelivery/models/Customer.java`

**Purpose:** Represents a customer in the system.

### Fields:
```java
private String id;              // Unique identifier
private String name;            // Customer name
private String email;           // Email address
private String phoneNumber;     // Phone number
private String deliveryAddress; // Default delivery address
```

### Methods:
- **Constructor:** `Customer(String id, String name, String email, String phoneNumber, String deliveryAddress)`
- **Getters:** All fields
- **Setters:** email, phoneNumber, deliveryAddress
- **toString():** Format: "Customer[id=X, name=Y, email=Z]"

---

## 4. Order.java
**Location:** `src/main/java/com/fooddelivery/models/Order.java`

**Purpose:** Represents a food delivery order. Will use Builder pattern for construction.

### Fields:
```java
private String orderId;                 // Unique identifier (auto-generated UUID)
private String customerId;              // Reference to customer
private String restaurantId;            // Reference to restaurant
private List<OrderItem> items;          // List of ordered items
private double totalPrice;              // Total price (calculated)
private OrderStatus status;             // Order status (enum)
private String deliveryAddress;         // Delivery address for this order
private String specialInstructions;     // Optional special instructions
```

### Nested Classes:

#### OrderItem (inner class):
```java
public static class OrderItem {
    private MenuItem menuItem;
    private int quantity;

    // Constructor: OrderItem(MenuItem menuItem, int quantity)
    // Getters: getMenuItem(), getQuantity()
    // Method: getSubtotal() - returns menuItem.getBasePrice() * quantity
}
```

#### OrderStatus (enum):
```java
public enum OrderStatus {
    PENDING,           // Order created
    VALIDATED,         // Passed all validations
    PAYMENT_PROCESSED, // Payment successful
    PREPARING,         // Restaurant is preparing food
    OUT_FOR_DELIVERY,  // Delivery in progress
    DELIVERED,         // Order delivered
    CANCELLED          // Order cancelled
}
```

### Methods:
- **Constructor:** Private - use Builder instead
- **Getters:** All fields
- **Setters:** totalPrice, status
- **toString():** Format: "Order[id=X, customer=Y, restaurant=Z, items=N, total=$T, status=S]"

### Important:
- DO NOT create a public constructor
- We will implement Builder pattern for this class later
- For now, you can create a simple version with public constructor just to test

---

## Testing Your Models

After implementing all 4 models, create a simple test file to verify they work:

**TestModels.java:**
```java
package com.fooddelivery;

import com.fooddelivery.models.*;

public class TestModels {
    public static void main(String[] args) {
        // Test MenuItem
        MenuItem pizza = new MenuItem("ITEM001", "Margherita Pizza", 12.99, "Main Course", "Classic pizza");
        System.out.println(pizza);

        // Test Restaurant
        Restaurant restaurant = new Restaurant("REST001", "Pizza Palace", "Italian", "123 Main St");
        restaurant.addMenuItem(pizza);
        System.out.println(restaurant);

        // Test Customer
        Customer customer = new Customer("CUST001", "John Doe", "john@email.com", "1234567890", "456 Oak Ave");
        System.out.println(customer);

        // Test MenuItem clone (Prototype pattern)
        MenuItem specialPizza = pizza.clone();
        specialPizza.setBasePrice(9.99); // Daily special discount
        System.out.println("Original: " + pizza);
        System.out.println("Clone: " + specialPizza);
    }
}
```

---

## Implementation Order:

1. **MenuItem.java** (15 min) - Start here, simplest one with clone()
2. **Restaurant.java** (10 min) - Uses MenuItem
3. **Customer.java** (5 min) - Simplest, just fields and getters
4. **Order.java** (15 min) - Most complex, has nested classes

**Total time: ~45 minutes**

---

## Common Mistakes to Avoid:

1. **Package declaration:** Every file MUST start with `package com.fooddelivery.models;`
2. **Import statements:** Add `import java.util.*;` in files that use List or ArrayList
3. **Cloneable:** Don't forget `implements Cloneable` in MenuItem
4. **Private fields:** All fields should be private
5. **Initialize collections:** In Restaurant constructor, initialize menu with `new ArrayList<>()`

---

## After You Finish:

Let me review your code! I'll check:
- Correct package declarations
- Proper field encapsulation
- Complete getters/setters
- Working clone() method
- Good toString() implementations

Then we'll move to **Singleton pattern** (DatabaseConnection)!
