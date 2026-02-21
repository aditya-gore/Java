# Module 15: Design Patterns

## Table of Contents
- [Introduction](#introduction)
- [Creational Patterns](#creational-patterns)
- [Structural Patterns](#structural-patterns)
- [Behavioral Patterns](#behavioral-patterns)
- [Interview Quick Reference](#interview-quick-reference)

---

## Introduction

Design patterns are reusable solutions to common software design problems.

```
┌─────────────────────────────────────────────────────────────────────────┐
│                         Design Pattern Categories                        │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  CREATIONAL              STRUCTURAL             BEHAVIORAL              │
│  (Object creation)       (Composition)          (Communication)         │
│                                                                          │
│  • Singleton             • Adapter              • Strategy              │
│  • Factory Method        • Decorator            • Observer              │
│  • Abstract Factory      • Proxy                • Template Method       │
│  • Builder               • Facade               • Command               │
│  • Prototype             • Composite            • Iterator              │
│                          • Bridge               • State                 │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

---

## Creational Patterns

### 1. Singleton
Ensures only one instance exists.

```java
public class Singleton {
    private static volatile Singleton instance;
    
    private Singleton() {}
    
    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}
```

### 2. Factory Method
Creates objects without specifying exact class.

```java
public interface Animal {
    void speak();
}

public class Dog implements Animal {
    public void speak() { System.out.println("Woof!"); }
}

public class Cat implements Animal {
    public void speak() { System.out.println("Meow!"); }
}

public class AnimalFactory {
    public static Animal createAnimal(String type) {
        return switch (type) {
            case "dog" -> new Dog();
            case "cat" -> new Cat();
            default -> throw new IllegalArgumentException("Unknown type");
        };
    }
}

// Usage
Animal animal = AnimalFactory.createAnimal("dog");
animal.speak();
```

### 3. Builder
Constructs complex objects step by step.

```java
public class User {
    private final String name;
    private final int age;
    private final String email;
    private final String phone;
    
    private User(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.email = builder.email;
        this.phone = builder.phone;
    }
    
    public static class Builder {
        private String name;
        private int age;
        private String email;
        private String phone;
        
        public Builder name(String name) {
            this.name = name;
            return this;
        }
        
        public Builder age(int age) {
            this.age = age;
            return this;
        }
        
        public Builder email(String email) {
            this.email = email;
            return this;
        }
        
        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }
        
        public User build() {
            return new User(this);
        }
    }
}

// Usage
User user = new User.Builder()
    .name("Alice")
    .age(25)
    .email("alice@example.com")
    .build();
```

---

## Structural Patterns

### 1. Adapter
Converts interface of one class to another.

```java
// Existing interface
interface MediaPlayer {
    void play(String filename);
}

// New interface we need to adapt
interface AdvancedMediaPlayer {
    void playVlc(String filename);
    void playMp4(String filename);
}

// Adapter
class MediaAdapter implements MediaPlayer {
    private AdvancedMediaPlayer advancedPlayer;
    
    public MediaAdapter(String audioType) {
        if (audioType.equals("vlc")) {
            advancedPlayer = new VlcPlayer();
        } else if (audioType.equals("mp4")) {
            advancedPlayer = new Mp4Player();
        }
    }
    
    @Override
    public void play(String filename) {
        if (filename.endsWith(".vlc")) {
            advancedPlayer.playVlc(filename);
        } else if (filename.endsWith(".mp4")) {
            advancedPlayer.playMp4(filename);
        }
    }
}
```

### 2. Decorator
Adds behavior dynamically.

```java
interface Coffee {
    double getCost();
    String getDescription();
}

class SimpleCoffee implements Coffee {
    public double getCost() { return 2.0; }
    public String getDescription() { return "Simple coffee"; }
}

// Decorator
abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;
    
    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }
    
    public double getCost() { return coffee.getCost() + 0.5; }
    public String getDescription() { return coffee.getDescription() + ", milk"; }
}

class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }
    
    public double getCost() { return coffee.getCost() + 0.2; }
    public String getDescription() { return coffee.getDescription() + ", sugar"; }
}

// Usage
Coffee coffee = new MilkDecorator(new SugarDecorator(new SimpleCoffee()));
// Cost: 2.0 + 0.2 + 0.5 = 2.7
```

### 3. Proxy
Controls access to another object.

```java
interface Image {
    void display();
}

class RealImage implements Image {
    private String filename;
    
    public RealImage(String filename) {
        this.filename = filename;
        loadFromDisk();
    }
    
    private void loadFromDisk() {
        System.out.println("Loading " + filename);
    }
    
    public void display() {
        System.out.println("Displaying " + filename);
    }
}

// Proxy - lazy loading
class ProxyImage implements Image {
    private RealImage realImage;
    private String filename;
    
    public ProxyImage(String filename) {
        this.filename = filename;
    }
    
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(filename);  // Load only when needed
        }
        realImage.display();
    }
}
```

---

## Behavioral Patterns

### 1. Strategy
Defines a family of interchangeable algorithms.

```java
interface PaymentStrategy {
    void pay(double amount);
}

class CreditCardPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " with credit card");
    }
}

class PayPalPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " with PayPal");
    }
}

class ShoppingCart {
    private PaymentStrategy paymentStrategy;
    
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.paymentStrategy = strategy;
    }
    
    public void checkout(double amount) {
        paymentStrategy.pay(amount);
    }
}

// Usage
ShoppingCart cart = new ShoppingCart();
cart.setPaymentStrategy(new CreditCardPayment());
cart.checkout(100);
```

### 2. Observer
Notifies dependents of state changes.

```java
interface Observer {
    void update(String message);
}

class NewsAgency {
    private List<Observer> observers = new ArrayList<>();
    
    public void addObserver(Observer observer) {
        observers.add(observer);
    }
    
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }
    
    public void notifyObservers(String news) {
        for (Observer observer : observers) {
            observer.update(news);
        }
    }
}

class NewsSubscriber implements Observer {
    private String name;
    
    public NewsSubscriber(String name) {
        this.name = name;
    }
    
    public void update(String news) {
        System.out.println(name + " received: " + news);
    }
}
```

### 3. Template Method
Defines algorithm skeleton, allowing subclasses to customize steps.

```java
abstract class DataProcessor {
    // Template method
    public final void process() {
        readData();
        processData();
        writeData();
    }
    
    abstract void readData();
    abstract void processData();
    abstract void writeData();
}

class CSVProcessor extends DataProcessor {
    void readData() { System.out.println("Reading CSV"); }
    void processData() { System.out.println("Processing CSV"); }
    void writeData() { System.out.println("Writing CSV"); }
}
```

---

## Interview Quick Reference

### Pattern Summary

| Pattern | Purpose | Example |
|---------|---------|---------|
| Singleton | One instance | Database connection |
| Factory | Create without specifying class | Shape factory |
| Builder | Complex construction | StringBuilder |
| Adapter | Interface conversion | Arrays.asList() |
| Decorator | Add behavior | BufferedReader |
| Proxy | Control access | Lazy loading |
| Strategy | Interchangeable algorithms | Comparator |
| Observer | State change notification | Event listeners |
| Template | Algorithm skeleton | AbstractList |

### Common Questions

**Q1: Difference between Factory and Abstract Factory?**
- Factory: Creates one product type
- Abstract Factory: Creates families of related products

**Q2: When to use Decorator vs Inheritance?**
- Decorator: Runtime flexibility, multiple combinations
- Inheritance: Compile-time, simpler

**Q3: Real-world Singleton examples?**
- Logger, Configuration, Thread pool, Database connection pool

---

## Next Steps

1. Implement each pattern
2. Take the quiz
3. Review Interview Questions Bank
