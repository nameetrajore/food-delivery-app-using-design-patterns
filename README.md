# 🍕 Food Delivery System - Design Patterns Learning Project

Learn **11 essential design patterns** in **4 hours** by building a real-world application with **AI guidance**.

[![Java](https://img.shields.io/badge/Java-11+-orange.svg)](https://www.oracle.com/java/)
[![Design Patterns](https://img.shields.io/badge/Design_Patterns-11-blue.svg)]()
[![Built with Claude](https://img.shields.io/badge/Built_with-Claude_Code-5C5CFF)]()

---

## 🤖 About This Project

This entire food delivery system was **built in ~4 hours using Claude Code** as a learning exercise for a technical interview. Instead of reading about design patterns, I built a real application with AI guidance - implementing, debugging, and understanding each pattern through hands-on coding.

**The result:** A working application demonstrating 11 design patterns that I can confidently explain in interviews.

---

## 🎯 Want to Learn Design Patterns the Same Way?

You can recreate this learning experience! Use this prompt with Claude Code:

### 📋 Copy-Paste Prompt:

```
I want to learn design patterns by building a real-world project.

Create a Food Delivery System (like UberEats/DoorDash) that demonstrates
11 design patterns working together:

REQUIREMENTS:
- Use Java
- Build ONE cohesive application (not isolated examples)
- Implement these patterns:
  * Creational: Singleton, Factory, Builder, Prototype
  * Structural: Decorator, Adapter, Facade
  * Behavioral: Strategy, Observer, Chain of Responsibility, Command

PROJECT FEATURES:
- Restaurant management with menus
- Order creation and processing
- Multiple payment methods (Credit Card, UPI, Wallet)
- Dynamic pricing (tax, delivery fee, discounts)
- Order validation pipeline
- Notifications to stakeholders
- Third-party delivery integration
- Order operations with undo capability

TEACHING APPROACH:
- Guide me to implement each pattern myself
- Explain WHY each pattern is used
- Show me when I make mistakes and help me fix them
- Create test files to verify each pattern works
- Build incrementally, one pattern at a time

DELIVERABLES:
- Working application demonstrating all patterns together
- Comprehensive README with:
  * Each pattern explained with real examples
  * When to use each pattern
  * Interview Q&A section
- Clean project structure ready for GitHub
- Individual tests for each pattern

LEARNING STYLE:
- I'm new to design patterns, explain concepts clearly
- Let me write the code, you review and guide
- Use realistic scenarios, not toy examples
- Prepare me for technical interviews

Start by explaining the project structure and which pattern
we'll implement first. Let's build this step by step!
```

---

## 🚀 Quick Start (Run This Project)

### 1. Clone & Navigate
```bash
git clone <your-repo-url>
cd design-patterns
```

### 2. Compile
```bash
mkdir -p bin
javac -d bin src/main/java/com/fooddelivery/**/*.java src/test/java/com/fooddelivery/FoodDeliveryApp.java
```

### 3. Run the Complete Demo
```bash
java -cp bin com.fooddelivery.FoodDeliveryApp
```

**You'll see all 11 patterns working together in a complete order flow!** 🎉

---

## 📁 What's Included

```
design-patterns/
├── src/main/java/com/fooddelivery/
│   ├── models/           # Domain models (Builder, Prototype)
│   ├── payment/          # Factory + Strategy patterns
│   ├── pricing/          # Decorator pattern
│   ├── notifications/    # Observer pattern
│   ├── validation/       # Chain of Responsibility
│   ├── commands/         # Command pattern (with undo)
│   ├── delivery/         # Adapter pattern
│   ├── database/         # Singleton pattern
│   └── facade/           # Facade pattern (ties everything)
├── src/test/java/com/fooddelivery/
│   ├── FoodDeliveryApp.java    # Main demo (ALL patterns)
│   ├── TestPayment.java         # Factory + Strategy demo
│   ├── TestPricing.java         # Decorator demo
│   ├── TestObserver.java        # Observer demo
│   ├── TestValidation.java     # Chain of Responsibility demo
│   ├── TestCommand.java         # Command demo
│   └── TestAdapter.java         # Adapter demo
├── DESIGN_PATTERNS.md    # Deep dive on all 11 patterns
├── QUICKSTART.md         # Interview demo script
└── MODEL_SPECS.md        # Technical specifications
```

---

## 🎓 What You'll Learn

### Patterns Implemented

**Creational (4):**
- **Singleton** - Single database connection instance
- **Factory** - Create payment processors dynamically
- **Builder** - Fluent API for order creation
- **Prototype** - Clone menu items for daily specials

**Structural (3):**
- **Decorator** - Stack pricing modifications (tax, delivery, discount)
- **Adapter** - Integrate third-party delivery APIs (Uber, DoorDash)
- **Facade** - Simple interface to complex order processing

**Behavioral (4):**
- **Strategy** - Multiple payment method implementations
- **Observer** - Notify stakeholders on order updates
- **Chain of Responsibility** - Order validation pipeline
- **Command** - Order operations with undo/redo

➡️ **[Full Pattern Details](DESIGN_PATTERNS.md)** - Deep dive with examples and interview tips

---

## 🎯 Run Individual Pattern Tests

Test each pattern separately:

```bash
# Compile all tests first
javac -d bin src/main/java/com/fooddelivery/**/*.java src/test/java/com/fooddelivery/*.java

# Run specific tests
java -cp bin com.fooddelivery.TestPayment      # Factory + Strategy
java -cp bin com.fooddelivery.TestPricing      # Decorator
java -cp bin com.fooddelivery.TestObserver     # Observer
java -cp bin com.fooddelivery.TestValidation   # Chain of Responsibility
java -cp bin com.fooddelivery.TestCommand      # Command (undo/redo)
java -cp bin com.fooddelivery.TestAdapter      # Adapter
```

---

## 💼 Interview Preparation

### Quick Demo Script

**For your interview:**

1. **Show the complete demo** (30 seconds)
```bash
java -cp bin com.fooddelivery.FoodDeliveryApp
```

2. **Highlight key points** (2 minutes)
- "Built in 4 hours with Claude Code to learn design patterns"
- "Demonstrates 11 patterns in a real food delivery system"
- "Each pattern solves a specific real-world problem"

3. **Deep dive on request** (5-10 minutes)
- Pick any pattern to explain in detail
- Show the code and explain trade-offs
- Discuss when to use vs when not to use

➡️ **[Full Interview Guide](QUICKSTART.md)** - Talking points, Q&A, demo script

---

## 📚 Documentation

| File | Purpose |
|------|---------|
| **[DESIGN_PATTERNS.md](DESIGN_PATTERNS.md)** | Deep dive: All 11 patterns with examples, when to use, interview tips |
| **[QUICKSTART.md](QUICKSTART.md)** | Demo script, talking points, interview Q&A |
| **[MODEL_SPECS.md](MODEL_SPECS.md)** | Technical specifications of domain models |

---

## 🏗️ Project Architecture

```
Order Flow:
┌─────────────┐
│   Client    │
└──────┬──────┘
       │
       ↓
┌──────────────────┐
│  Facade Pattern  │  ← Simple interface
│  (OrderService)  │
└─────┬────────────┘
      │
      ├─→ Chain of Responsibility (Validation)
      ├─→ Decorator (Pricing)
      ├─→ Factory + Strategy (Payment)
      ├─→ Command (Order operations)
      ├─→ Observer (Notifications)
      └─→ Adapter (Delivery partner)

Models:
- Builder Pattern (Order creation)
- Prototype Pattern (MenuItem cloning)
- Singleton Pattern (Database connection)
```

---

## ⚡ Key Features

✅ **Working Application** - Not just code snippets, complete order flow
✅ **Real-world Scenarios** - Payment processing, notifications, third-party APIs
✅ **Interview Ready** - Explain any pattern confidently
✅ **Clean Architecture** - SOLID principles, proper package structure
✅ **Testable Code** - Individual tests for each pattern
✅ **AI-Guided Learning** - Built with Claude Code in 4 hours

---

## 🎓 Learning Outcomes

After completing this project (or building it yourself with the prompt above):

- ✅ Deep understanding of 11 essential design patterns
- ✅ Know WHEN and WHY to use each pattern
- ✅ Can explain patterns in technical interviews
- ✅ Understand how patterns work together in real systems
- ✅ Have a portfolio piece to showcase
- ✅ Experience building with AI assistance

---

## 🤝 How Claude Code Helped

**Claude Code served as:**
- **Tutor** - Explained each pattern before implementation
- **Code Reviewer** - Caught mistakes and guided corrections
- **Architect** - Designed overall system structure
- **Debugger** - Helped fix compilation and logic errors
- **Interviewer** - Prepared Q&A and talking points

**I implemented the code** with guidance, ensuring I understood every pattern deeply.

---

## 💡 Why This Approach Works

**Traditional learning:**
- Read documentation → Memorize → Forget after interview

**AI-guided learning:**
- Build real project → Debug errors → Understand deeply → Retain knowledge

**The difference:** Active coding with immediate feedback creates lasting understanding.

---

## 🙏 Acknowledgments

- **Claude Code** - For making design pattern learning interactive and practical
- **Gang of Four** - For documenting these timeless patterns
- **The Java community** - For best practices and resources

---

## 📖 Next Steps

1. **Run the demo** - See all patterns in action
2. **Read [DESIGN_PATTERNS.md](DESIGN_PATTERNS.md)** - Understand each pattern deeply
3. **Try the prompt yourself** - Build your own version with AI guidance
4. **Modify and experiment** - Best way to truly learn
5. **Use in interviews** - Demonstrate real understanding

---

**Built in 4 hours with Claude Code as an interview preparation exercise** ⚡

*This project demonstrates what's possible when you combine AI tools with focused learning goals*
