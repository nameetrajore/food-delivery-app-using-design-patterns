# 🍕 Food Delivery System - Design Patterns in Action

A comprehensive **Java application** demonstrating **11 essential design patterns** working together in a real-world food delivery system. Built as a learning project and interview preparation resource.

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)
[![Design Patterns](https://img.shields.io/badge/Design_Patterns-11-blue.svg)]()

## 📋 Table of Contents

- [Overview](#overview)
- [Design Patterns Implemented](#design-patterns-implemented)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Design Patterns Deep Dive](#design-patterns-deep-dive)
- [Interview Preparation](#interview-preparation)
- [Key Learnings](#key-learnings)

---

## 🎯 Overview

This project implements a **functional food delivery system** similar to UberEats or DoorDash, showcasing how multiple design patterns work together to solve real-world software engineering challenges.

### Why This Project?

- **Learn by doing**: See patterns in action, not just theory
- **Interview ready**: Demonstrate deep understanding of design patterns
- **Real-world application**: Patterns solve actual problems, not contrived examples
- **Best practices**: Clean code, SOLID principles, proper architecture

### What's Included?

- ✅ 11 Design Patterns (Creational, Structural, Behavioral)
- ✅ Complete working application with order flow
- ✅ Comprehensive test suite demonstrating each pattern
- ✅ Production-ready code structure
- ✅ Detailed documentation and comments

---

## 🏗️ Design Patterns Implemented

### Creational Patterns (4)

| Pattern | Purpose | Implementation |
|---------|---------|----------------|
| **Singleton** | Ensure single instance | `DatabaseConnection` - One DB connection for entire app |
| **Factory** | Object creation without specifying class | `PaymentFactory` - Creates payment processors dynamically |
| **Builder** | Construct complex objects step-by-step | `Order.Builder` - Fluent API for building orders |
| **Prototype** | Clone objects instead of creating new | `MenuItem.clone()` - Copy menu items for daily specials |

### Structural Patterns (3)

| Pattern | Purpose | Implementation |
|---------|---------|----------------|
| **Decorator** | Add responsibilities dynamically | `TaxDecorator`, `DeliveryDecorator` - Stack pricing modifications |
| **Adapter** | Make incompatible interfaces work together | `UberAdapter`, `DoorDashAdapter` - Integrate third-party APIs |
| **Facade** | Simplified interface to complex subsystem | `OrderService` - Orchestrates all subsystems with simple API |

### Behavioral Patterns (4)

| Pattern | Purpose | Implementation |
|---------|---------|----------------|
| **Strategy** | Define family of interchangeable algorithms | `PaymentProcessor` - Multiple payment methods |
| **Observer** | Notify dependents when state changes | `OrderSubject` - Notify stakeholders on order updates |
| **Chain of Responsibility** | Pass request through chain of handlers | `OrderValidator` - Validation pipeline |
| **Command** | Encapsulate request as object (undo/redo) | `PlaceOrderCommand` - Order operations with undo |

---

## 📁 Project Structure

```
design-patterns/
├── src/
│   ├── main/java/com/fooddelivery/
│   │   ├── models/              # Domain models
│   │   │   ├── Order.java       # Builder pattern
│   │   │   ├── MenuItem.java    # Prototype pattern
│   │   │   ├── Restaurant.java
│   │   │   └── Customer.java
│   │   ├── payment/             # Factory + Strategy
│   │   │   ├── PaymentFactory.java
│   │   │   ├── PaymentProcessor.java (interface)
│   │   │   ├── CreditCardPaymentProcessor.java
│   │   │   ├── UPIPaymentProcessor.java
│   │   │   └── WalletPaymentProcessor.java
│   │   ├── pricing/             # Decorator pattern
│   │   │   ├── Price.java (interface)
│   │   │   ├── BasePrice.java
│   │   │   ├── TaxDecorator.java
│   │   │   ├── DeliveryDecorator.java
│   │   │   └── DiscountDecorator.java
│   │   ├── notifications/       # Observer pattern
│   │   │   ├── OrderObserver.java (interface)
│   │   │   ├── OrderSubject.java
│   │   │   ├── CustomerNotifier.java
│   │   │   ├── RestaurantNotifier.java
│   │   │   └── DeliveryPartnerNotifier.java
│   │   ├── validation/          # Chain of Responsibility
│   │   │   ├── OrderValidator.java (abstract)
│   │   │   ├── RestaurantOpenValidator.java
│   │   │   ├── ItemAvailabilityValidator.java
│   │   │   ├── PaymentValidator.java
│   │   │   └── DeliveryZoneValidator.java
│   │   ├── commands/            # Command pattern
│   │   │   ├── OrderCommand.java (interface)
│   │   │   ├── PlaceOrderCommand.java
│   │   │   ├── CancelOrderCommand.java
│   │   │   ├── UpdateOrderStatusCommand.java
│   │   │   └── OrderCommandInvoker.java
│   │   ├── delivery/            # Adapter pattern
│   │   │   ├── DeliveryPartner.java (interface)
│   │   │   ├── UberDeliveryAPI.java (third-party)
│   │   │   ├── UberDeliveryAdapter.java
│   │   │   ├── DoorDashAPI.java (third-party)
│   │   │   └── DoorDashAdapter.java
│   │   ├── database/            # Singleton pattern
│   │   │   └── DatabaseConnection.java
│   │   └── facade/              # Facade pattern
│   │       └── OrderService.java
│   └── test/java/com/fooddelivery/
│       ├── FoodDeliveryApp.java  # Main demo - ALL patterns
│       ├── TestModels.java
│       ├── TestPayment.java
│       ├── TestPricing.java
│       ├── TestObserver.java
│       ├── TestValidation.java
│       ├── TestCommand.java
│       └── TestAdapter.java
├── MODEL_SPECS.md
└── README.md
```

---

## 🚀 Getting Started

### Prerequisites

- Java 11 or higher
- Basic understanding of OOP concepts

### Quick Start

1. **Clone the repository**
```bash
git clone https://github.com/yourusername/design-patterns.git
cd design-patterns
```

2. **Compile the project**
```bash
mkdir -p bin
javac -d bin src/main/java/com/fooddelivery/**/*.java src/test/java/com/fooddelivery/FoodDeliveryApp.java
```

3. **Run the complete demo**
```bash
java -cp bin com.fooddelivery.FoodDeliveryApp
```

### Run Individual Pattern Tests

```bash
# Test payment patterns (Factory + Strategy)
java -cp bin com.fooddelivery.TestPayment

# Test pricing (Decorator)
java -cp bin com.fooddelivery.TestPricing

# Test notifications (Observer)
java -cp bin com.fooddelivery.TestObserver

# Test validation (Chain of Responsibility)
java -cp bin com.fooddelivery.TestValidation

# Test commands (Command with undo)
java -cp bin com.fooddelivery.TestCommand

# Test delivery adapters (Adapter)
java -cp bin com.fooddelivery.TestAdapter
```

---

## 🎓 Design Patterns Deep Dive

### 1. Singleton Pattern

**Problem:** Database connections are expensive. Creating multiple instances wastes resources.

**Solution:** Ensure only one `DatabaseConnection` instance exists.

**Implementation:**
```java
public class DatabaseConnection {
    private static DatabaseConnection instance;

    private DatabaseConnection() {
        // Private constructor
    }

    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
}
```

**When to use:**
- Database connections
- Configuration managers
- Logging services
- Thread pools

**Interview tip:** Always mention thread-safety (use `synchronized` or eager initialization).

---

### 2. Factory Pattern

**Problem:** Client code shouldn't know which concrete class to instantiate.

**Solution:** Factory decides which class to create based on input.

**Implementation:**
```java
public class PaymentFactory {
    public static PaymentProcessor createPaymentProcessor(String type, String details) {
        switch(type) {
            case "CREDIT_CARD": return new CreditCardPaymentProcessor(details);
            case "UPI": return new UPIPaymentProcessor(details);
            case "WALLET": return new WalletPaymentProcessor(details);
            default: return null;
        }
    }
}
```

**When to use:**
- Multiple implementations of an interface
- Object creation is complex
- Decouple creation from usage

**Interview tip:** Explain difference from Abstract Factory (family of related objects vs single object).

---

### 3. Builder Pattern

**Problem:** Constructor with many parameters is hard to read and maintain.

**Solution:** Build complex objects step-by-step with fluent API.

**Implementation:**
```java
Order order = Order.builder("CUST001")
    .setRestaurantId("REST001")
    .addItem(pizza, 2)
    .setDeliveryAddress("123 Main St")
    .build();
```

**When to use:**
- Objects with many optional parameters
- Step-by-step construction needed
- Immutable objects

**Interview tip:** Compare with telescoping constructor anti-pattern.

---

### 4. Prototype Pattern

**Problem:** Creating objects from scratch is expensive.

**Solution:** Clone existing objects and modify as needed.

**Implementation:**
```java
MenuItem originalPizza = new MenuItem("ITEM001", "Pizza", 12.99, ...);
MenuItem specialPizza = originalPizza.clone();
specialPizza.setBasePrice(9.99); // Daily special
```

**When to use:**
- Object creation is costly
- Need similar objects with slight variations
- Avoid subclassing

**Interview tip:** Mention shallow vs deep copy considerations.

---

### 5. Decorator Pattern

**Problem:** Adding functionality with inheritance leads to class explosion.

**Solution:** Wrap objects dynamically to add responsibilities.

**Implementation:**
```java
Price price = new BasePrice(100.0, "Order Total");
price = new TaxDecorator(price, 10);        // Add 10% tax
price = new DeliveryDecorator(price, 5.0);  // Add $5 delivery
price = new DiscountDecorator(price, 15);   // Apply 15% discount
System.out.println(price.getPrice());       // Final price
```

**When to use:**
- Add features dynamically at runtime
- Alternative to subclassing
- Single Responsibility Principle

**Interview tip:** Explain how it differs from inheritance and when to prefer each.

---

### 6. Adapter Pattern

**Problem:** Third-party libraries have incompatible interfaces.

**Solution:** Create adapter to translate between interfaces.

**Implementation:**
```java
// Your interface
interface DeliveryPartner {
    void assignDelivery(String orderId, String from, String to);
}

// Uber's different interface
class UberAPI {
    void schedulePickup(String orderNum, String fromLoc, String toLoc);
}

// Adapter
class UberAdapter implements DeliveryPartner {
    private UberAPI uberAPI = new UberAPI();

    public void assignDelivery(String orderId, String from, String to) {
        uberAPI.schedulePickup(orderId, from, to); // Translate
    }
}
```

**When to use:**
- Integrate legacy code
- Third-party libraries with different interfaces
- Make incompatible interfaces work together

**Interview tip:** Distinguish from Facade (Adapter changes interface, Facade simplifies it).

---

### 7. Facade Pattern

**Problem:** Complex subsystem with many classes is hard to use.

**Solution:** Provide simple, unified interface to complex subsystem.

**Implementation:**
```java
// Instead of client managing 6+ subsystems:
orderService.placeOrder(order, paymentType, details);

// Facade orchestrates:
// 1. Validation (Chain of Responsibility)
// 2. Pricing (Decorator)
// 3. Payment (Factory + Strategy)
// 4. Commands (Command pattern)
// 5. Notifications (Observer)
// 6. Delivery (Adapter)
```

**When to use:**
- Simplify complex systems
- Provide entry point to layered software
- Reduce coupling between client and subsystem

**Interview tip:** Explain it doesn't prevent direct subsystem access if needed.

---

### 8. Strategy Pattern

**Problem:** Multiple algorithms for same task, avoid if-else chains.

**Solution:** Encapsulate each algorithm as separate strategy class.

**Implementation:**
```java
interface PaymentProcessor {
    boolean processPayment(double amount);
}

class CreditCardPayment implements PaymentProcessor { ... }
class UPIPayment implements PaymentProcessor { ... }
class WalletPayment implements PaymentProcessor { ... }

// Client uses interface, not concrete classes
PaymentProcessor processor = PaymentFactory.create("UPI", details);
processor.processPayment(100.0);
```

**When to use:**
- Multiple algorithms for same task
- Replace conditionals with polymorphism
- Algorithm should be interchangeable at runtime

**Interview tip:** Explain difference from Factory (Factory creates, Strategy defines behavior).

---

### 9. Observer Pattern

**Problem:** When one object changes, multiple objects need to know.

**Solution:** Subject maintains list of observers and notifies them automatically.

**Implementation:**
```java
// Subject
OrderSubject orderSubject = new OrderSubject();
orderSubject.addObserver(new CustomerNotifier("John"));
orderSubject.addObserver(new RestaurantNotifier("Pizza Palace"));
orderSubject.addObserver(new DeliveryPartnerNotifier("Raj"));

// When order status changes, all observers notified automatically
orderSubject.notifyObservers(order, "PENDING", "DELIVERED");
```

**When to use:**
- Event handling systems
- Publish-subscribe mechanisms
- Model-View architecture (MVC)
- Real-time notifications

**Interview tip:** Mention push vs pull models and potential memory leak issues.

---

### 10. Chain of Responsibility Pattern

**Problem:** Request needs multiple validations, avoid nested if-else.

**Solution:** Chain handlers, each decides to process or pass along.

**Implementation:**
```java
// Build chain
OrderValidator chain = new RestaurantOpenValidator();
chain.setNext(new ItemAvailabilityValidator());
     .setNext(new PaymentValidator())
     .setNext(new DeliveryZoneValidator());

// Request passes through chain
boolean isValid = chain.validate(order);
```

**When to use:**
- Validation pipelines
- Request processing with multiple handlers
- Middleware architectures
- Support ticket escalation

**Interview tip:** Explain how it promotes Single Responsibility and Open/Closed principles.

---

### 11. Command Pattern

**Problem:** Need to parameterize operations, queue them, or support undo.

**Solution:** Encapsulate request as object with execute() and undo() methods.

**Implementation:**
```java
OrderCommand placeOrder = new PlaceOrderCommand(order);
OrderCommand cancelOrder = new CancelOrderCommand(order);

OrderCommandInvoker invoker = new OrderCommandInvoker();
invoker.executeCommand(placeOrder);   // Execute
invoker.executeCommand(cancelOrder);   // Execute
invoker.undoLastCommand();             // Undo cancel
```

**When to use:**
- Undo/Redo functionality
- Queueing operations
- Logging/auditing
- Macro recording

**Interview tip:** Explain how Command differs from Strategy (Command encapsulates action, Strategy encapsulates algorithm).

---

## 🎯 Interview Preparation

### Common Questions & Answers

**Q: "Why use patterns? They add complexity."**

A: "Patterns solve recurring problems with proven solutions. They improve:
- Code maintainability (clear structure)
- Scalability (easy to extend)
- Communication (shared vocabulary)
- Testability (loose coupling)

Yes, they add abstraction, but for complex systems, they reduce overall complexity by organizing code logically."

---

**Q: "How do you decide which pattern to use?"**

A: "I follow this process:
1. Identify the problem clearly
2. Check if it matches a pattern's intent
3. Evaluate trade-offs (complexity vs benefits)
4. Consider team familiarity
5. Start simple, refactor to pattern when needed (YAGNI principle)"

---

**Q: "Can patterns be combined?"**

A: "Absolutely! This project demonstrates 11 patterns working together:
- Factory creates Strategy implementations (payments)
- Decorator wraps Strategy objects (pricing on payments)
- Facade orchestrates multiple patterns
- Command uses Strategy for execution
- Chain of Responsibility uses Strategy for validation

Real systems always combine patterns."

---

**Q: "What are anti-patterns?"**

A: "Common mistakes that seem like solutions but create problems:
- God Object: One class does everything
- Spaghetti Code: No structure, tangled dependencies
- Golden Hammer: Using same pattern for every problem
- Premature Optimization: Patterns before you need them

Know when NOT to use patterns is as important as knowing when to use them."

---

## 💡 Key Learnings

### Design Principles (SOLID)

This project demonstrates SOLID principles:

- **Single Responsibility**: Each validator does one thing
- **Open/Closed**: Add new payment methods without modifying factory
- **Liskov Substitution**: All PaymentProcessors interchangeable
- **Interface Segregation**: Small, focused interfaces (PaymentProcessor, OrderObserver)
- **Dependency Inversion**: Depend on abstractions (interfaces), not concrete classes

### When NOT to Use Patterns

- Simple applications (YAGNI - You Ain't Gonna Need It)
- Performance-critical tight loops
- When team doesn't understand the pattern
- When simpler solution exists

### Pattern Selection Guide

| Problem | Pattern(s) to Consider |
|---------|------------------------|
| Complex object creation | Factory, Builder, Prototype |
| Add functionality dynamically | Decorator, Strategy |
| Simplify complex system | Facade |
| Integrate external systems | Adapter |
| One-to-many notifications | Observer |
| Undo/Redo operations | Command |
| Multiple handlers for request | Chain of Responsibility |
| Single instance needed | Singleton |

---

## 📚 Resources

### Books
- **"Design Patterns: Elements of Reusable Object-Oriented Software"** - Gang of Four (GoF)
- **"Head First Design Patterns"** - Freeman & Freeman (beginner-friendly)
- **"Refactoring to Patterns"** - Joshua Kerievsky

### Online
- [Refactoring.Guru](https://refactoring.guru/design-patterns) - Excellent visual explanations
- [SourceMaking](https://sourcemaking.com/design_patterns) - Comprehensive catalog
- [Java Design Patterns](https://github.com/iluwatar/java-design-patterns) - Large collection

---

## 🙏 Acknowledgments

- Gang of Four for documenting these timeless patterns
- The Java community for best practices

---

*Built as a learning project and interview preparation resource*
