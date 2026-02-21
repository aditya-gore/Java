# Module 14: SOLID Principles

## Table of Contents
- [Introduction](#introduction)
- [Single Responsibility Principle](#single-responsibility-principle-srp)
- [Open/Closed Principle](#openclosed-principle-ocp)
- [Liskov Substitution Principle](#liskov-substitution-principle-lsp)
- [Interface Segregation Principle](#interface-segregation-principle-isp)
- [Dependency Inversion Principle](#dependency-inversion-principle-dip)
- [Interview Quick Reference](#interview-quick-reference)

---

## Introduction

SOLID principles are five design principles for writing maintainable, scalable code.

```
S - Single Responsibility Principle
O - Open/Closed Principle
L - Liskov Substitution Principle
I - Interface Segregation Principle
D - Dependency Inversion Principle
```

---

## Single Responsibility Principle (SRP)

**"A class should have only one reason to change."**

### Bad Example
```java
public class Employee {
    public void calculateSalary() { ... }
    public void saveToDatabase() { ... }     // DB responsibility
    public void generateReport() { ... }     // Reporting responsibility
    public void sendEmail() { ... }          // Email responsibility
}
```

### Good Example
```java
public class Employee {
    public void calculateSalary() { ... }
}

public class EmployeeRepository {
    public void save(Employee employee) { ... }
}

public class EmployeeReportGenerator {
    public void generateReport(Employee employee) { ... }
}

public class EmailService {
    public void sendEmail(String to, String message) { ... }
}
```

---

## Open/Closed Principle (OCP)

**"Software entities should be open for extension but closed for modification."**

### Bad Example
```java
public class PaymentProcessor {
    public void processPayment(String type, double amount) {
        if (type.equals("CREDIT_CARD")) {
            // Process credit card
        } else if (type.equals("PAYPAL")) {
            // Process PayPal
        }
        // Adding new payment type requires modifying this class
    }
}
```

### Good Example
```java
public interface PaymentMethod {
    void pay(double amount);
}

public class CreditCardPayment implements PaymentMethod {
    public void pay(double amount) { /* Credit card logic */ }
}

public class PayPalPayment implements PaymentMethod {
    public void pay(double amount) { /* PayPal logic */ }
}

// Adding new payment: Create new class, no modification needed
public class CryptoPayment implements PaymentMethod {
    public void pay(double amount) { /* Crypto logic */ }
}

public class PaymentProcessor {
    public void processPayment(PaymentMethod method, double amount) {
        method.pay(amount);
    }
}
```

---

## Liskov Substitution Principle (LSP)

**"Subtypes must be substitutable for their base types."**

### Bad Example
```java
public class Rectangle {
    protected int width;
    protected int height;
    
    public void setWidth(int w) { width = w; }
    public void setHeight(int h) { height = h; }
    public int getArea() { return width * height; }
}

public class Square extends Rectangle {
    @Override
    public void setWidth(int w) {
        width = w;
        height = w;  // Violates LSP - changes behavior
    }
    
    @Override
    public void setHeight(int h) {
        width = h;
        height = h;  // Violates LSP - changes behavior
    }
}

// Problem:
Rectangle rect = new Square();
rect.setWidth(5);
rect.setHeight(4);
// Expected area: 20, Actual area: 16 (LSP violated!)
```

### Good Example
```java
public interface Shape {
    int getArea();
}

public class Rectangle implements Shape {
    private int width;
    private int height;
    
    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    public int getArea() { return width * height; }
}

public class Square implements Shape {
    private int side;
    
    public Square(int side) {
        this.side = side;
    }
    
    public int getArea() { return side * side; }
}
```

---

## Interface Segregation Principle (ISP)

**"Clients should not be forced to depend on interfaces they don't use."**

### Bad Example
```java
public interface Worker {
    void work();
    void eat();
    void sleep();
}

public class Robot implements Worker {
    public void work() { /* Working */ }
    public void eat() { /* Robots don't eat! */ }  // Forced to implement
    public void sleep() { /* Robots don't sleep! */ }  // Forced to implement
}
```

### Good Example
```java
public interface Workable {
    void work();
}

public interface Eatable {
    void eat();
}

public interface Sleepable {
    void sleep();
}

public class Human implements Workable, Eatable, Sleepable {
    public void work() { /* Working */ }
    public void eat() { /* Eating */ }
    public void sleep() { /* Sleeping */ }
}

public class Robot implements Workable {
    public void work() { /* Working */ }
    // No need to implement eat() or sleep()
}
```

---

## Dependency Inversion Principle (DIP)

**"High-level modules should not depend on low-level modules. Both should depend on abstractions."**

### Bad Example
```java
public class EmailNotification {
    public void send(String message) { /* Send email */ }
}

public class OrderService {
    private EmailNotification notification = new EmailNotification();  // Tight coupling
    
    public void placeOrder(Order order) {
        // Process order
        notification.send("Order placed");  // Directly depends on EmailNotification
    }
}
```

### Good Example
```java
public interface NotificationService {
    void send(String message);
}

public class EmailNotification implements NotificationService {
    public void send(String message) { /* Send email */ }
}

public class SMSNotification implements NotificationService {
    public void send(String message) { /* Send SMS */ }
}

public class OrderService {
    private NotificationService notification;  // Depend on abstraction
    
    public OrderService(NotificationService notification) {
        this.notification = notification;  // Dependency injection
    }
    
    public void placeOrder(Order order) {
        // Process order
        notification.send("Order placed");
    }
}

// Usage
OrderService orderService = new OrderService(new EmailNotification());
// or
OrderService orderService = new OrderService(new SMSNotification());
```

---

## Interview Quick Reference

### Summary Table

| Principle | Key Idea | Benefit |
|-----------|----------|---------|
| SRP | One reason to change | Easier maintenance |
| OCP | Extend, don't modify | Reduce bugs |
| LSP | Substitutable subtypes | Reliable inheritance |
| ISP | Specific interfaces | No unused dependencies |
| DIP | Depend on abstractions | Loose coupling |

### Common Questions

**Q1: What is SOLID?**
Five design principles for maintainable OOP code.

**Q2: Which principle is violated?**
```java
class Bird { void fly() { } }
class Penguin extends Bird { void fly() { throw new Exception(); } }
```
Answer: Liskov Substitution Principle (LSP)

**Q3: Benefits of SOLID?**
- Maintainable code
- Testable code
- Flexible design
- Reduced coupling

---

## Next Steps

1. Refactor existing code using SOLID
2. Take the quiz
3. Move to Module 15: Design Patterns
