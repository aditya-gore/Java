# Module 06: Classes Deep Dive

## Table of Contents
- [Types of Classes](#types-of-classes)
- [Nested Classes](#nested-classes)
- [POJO and Java Beans](#pojo-and-java-beans)
- [Immutable Classes](#immutable-classes)
- [Singleton Pattern](#singleton-pattern)
- [Enum Classes](#enum-classes)
- [Records (Java 16+)](#records-java-16)
- [Interview Quick Reference](#interview-quick-reference)

---

## Types of Classes

```
┌─────────────────────────────────────────────────────────────────────────┐
│                         Types of Classes                                 │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  1. Regular/Concrete Class  - Standard class with full implementation   │
│  2. Abstract Class          - Cannot be instantiated, may have abstract │
│  3. Final Class             - Cannot be extended                        │
│  4. Nested Class           - Class defined inside another class         │
│     ├── Static Nested      - Static member of outer class               │
│     ├── Inner Class        - Non-static, tied to outer instance         │
│     ├── Local Class        - Defined inside a method                    │
│     └── Anonymous Class    - No name, defined and instantiated inline   │
│  5. Enum Class             - Fixed set of constants                     │
│  6. Record Class (Java 16+) - Immutable data carrier                    │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

---

## Nested Classes

### Static Nested Class

```java
public class Outer {
    private static String staticField = "Static Field";
    private String instanceField = "Instance Field";
    
    // Static nested class
    public static class StaticNested {
        public void display() {
            System.out.println(staticField);     // Can access outer static
            // System.out.println(instanceField); // ERROR: Cannot access instance
        }
    }
}

// Usage
Outer.StaticNested nested = new Outer.StaticNested();
nested.display();
```

### Inner Class (Non-static Nested)

```java
public class Outer {
    private String instanceField = "Outer Instance";
    
    // Inner class - requires outer instance
    public class Inner {
        public void display() {
            System.out.println(instanceField);  // Can access outer instance
            System.out.println(Outer.this.instanceField);  // Explicit outer reference
        }
    }
}

// Usage - needs outer instance
Outer outer = new Outer();
Outer.Inner inner = outer.new Inner();
inner.display();
```

### Local Class

```java
public class Outer {
    public void method() {
        final int localVar = 10;  // Must be effectively final
        
        // Local class - defined inside method
        class LocalClass {
            public void display() {
                System.out.println("Local var: " + localVar);
            }
        }
        
        LocalClass local = new LocalClass();
        local.display();
    }
}
```

### Anonymous Class

```java
public class AnonymousDemo {
    public static void main(String[] args) {
        // Anonymous class implementing interface
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Running in anonymous class");
            }
        };
        runnable.run();
        
        // Anonymous class extending class
        Thread thread = new Thread() {
            @Override
            public void run() {
                System.out.println("Thread running");
            }
        };
        thread.start();
    }
}
```

---

## POJO and Java Beans

### POJO (Plain Old Java Object)

A simple object with no special restrictions:

```java
public class Person {
    public String name;
    public int age;
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```

### Java Bean

A POJO with specific conventions:

```java
public class PersonBean implements java.io.Serializable {
    // 1. Fields must be private
    private String name;
    private int age;
    
    // 2. Must have no-arg constructor
    public PersonBean() {}
    
    // 3. Must have public getters/setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    
    // 4. Should implement Serializable
}
```

**Java Bean Rules:**
1. Private fields
2. Public no-arg constructor
3. Public getter/setter for each field
4. Implement Serializable (optional but common)

---

## Immutable Classes

An immutable class cannot be modified after creation.

### How to Create Immutable Class

```java
// Step 1: Make class final (prevent subclassing)
public final class ImmutablePerson {
    
    // Step 2: Make all fields private and final
    private final String name;
    private final int age;
    private final List<String> hobbies;
    
    // Step 3: Initialize all fields in constructor
    public ImmutablePerson(String name, int age, List<String> hobbies) {
        this.name = name;
        this.age = age;
        // Step 4: Deep copy mutable objects
        this.hobbies = new ArrayList<>(hobbies);
    }
    
    // Step 5: Only provide getters, no setters
    public String getName() { return name; }
    public int getAge() { return age; }
    
    // Step 6: Return copies of mutable objects
    public List<String> getHobbies() {
        return new ArrayList<>(hobbies);  // Return copy, not original
    }
    
    // Optional: Provide "with" methods for modifications
    public ImmutablePerson withAge(int newAge) {
        return new ImmutablePerson(this.name, newAge, this.hobbies);
    }
}
```

### Rules for Immutability

```
┌─────────────────────────────────────────────────────────────────────────┐
│                    Rules for Immutable Classes                           │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  1. ✓ Make the class final                                              │
│  2. ✓ Make all fields private and final                                 │
│  3. ✓ Don't provide setter methods                                      │
│  4. ✓ Initialize all fields via constructor                             │
│  5. ✓ Deep copy mutable objects in constructor                          │
│  6. ✓ Return copies of mutable objects in getters                       │
│  7. ✓ Don't allow subclasses to override methods                        │
│                                                                          │
│  EXAMPLES: String, Integer, LocalDate, BigDecimal                       │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

---

## Singleton Pattern

Ensures only one instance of a class exists.

### Basic Singleton (Not Thread-Safe)

```java
public class BasicSingleton {
    private static BasicSingleton instance;
    
    private BasicSingleton() {}  // Private constructor
    
    public static BasicSingleton getInstance() {
        if (instance == null) {
            instance = new BasicSingleton();
        }
        return instance;
    }
}
```

### Thread-Safe Singleton (Double-Checked Locking)

```java
public class ThreadSafeSingleton {
    private static volatile ThreadSafeSingleton instance;
    
    private ThreadSafeSingleton() {}
    
    public static ThreadSafeSingleton getInstance() {
        if (instance == null) {                    // First check
            synchronized (ThreadSafeSingleton.class) {
                if (instance == null) {            // Second check
                    instance = new ThreadSafeSingleton();
                }
            }
        }
        return instance;
    }
}
```

### Bill Pugh Singleton (Recommended)

```java
public class BillPughSingleton {
    private BillPughSingleton() {}
    
    // Inner class is not loaded until getInstance() is called
    private static class SingletonHelper {
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }
    
    public static BillPughSingleton getInstance() {
        return SingletonHelper.INSTANCE;
    }
}
```

### Enum Singleton (Best - Serialization Safe)

```java
public enum EnumSingleton {
    INSTANCE;
    
    private String data;
    
    public void setData(String data) {
        this.data = data;
    }
    
    public String getData() {
        return data;
    }
}

// Usage
EnumSingleton.INSTANCE.setData("Hello");
```

---

## Enum Classes

Enums are special classes representing a fixed set of constants.

### Basic Enum

```java
public enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

// Usage
Day today = Day.MONDAY;
System.out.println(today);        // MONDAY
System.out.println(today.name()); // MONDAY
System.out.println(today.ordinal()); // 0

// Iterate
for (Day d : Day.values()) {
    System.out.println(d);
}

// Switch
switch (today) {
    case MONDAY -> System.out.println("Start of week");
    case FRIDAY -> System.out.println("Almost weekend");
    case SATURDAY, SUNDAY -> System.out.println("Weekend!");
    default -> System.out.println("Midweek");
}
```

### Enum with Fields and Methods

```java
public enum Planet {
    MERCURY(3.303e+23, 2.4397e6),
    VENUS(4.869e+24, 6.0518e6),
    EARTH(5.976e+24, 6.37814e6),
    MARS(6.421e+23, 3.3972e6);
    
    private final double mass;   // in kilograms
    private final double radius; // in meters
    
    // Constructor must be private
    Planet(double mass, double radius) {
        this.mass = mass;
        this.radius = radius;
    }
    
    public double getMass() { return mass; }
    public double getRadius() { return radius; }
    
    // Can have methods
    public double surfaceGravity() {
        final double G = 6.67300E-11;
        return G * mass / (radius * radius);
    }
}

// Usage
System.out.println(Planet.EARTH.getMass());
System.out.println(Planet.EARTH.surfaceGravity());
```

### Enum Implementing Interface

```java
public interface Describable {
    String getDescription();
}

public enum Status implements Describable {
    PENDING("Waiting for processing"),
    APPROVED("Request approved"),
    REJECTED("Request rejected");
    
    private final String description;
    
    Status(String description) {
        this.description = description;
    }
    
    @Override
    public String getDescription() {
        return description;
    }
}
```

---

## Records (Java 16+)

Records are immutable data carriers with auto-generated methods.

### Basic Record

```java
// This single line creates:
// - private final fields
// - constructor
// - getters (name(), age())
// - equals(), hashCode(), toString()
public record Person(String name, int age) {}

// Usage
Person person = new Person("Alice", 30);
System.out.println(person.name());     // Alice
System.out.println(person.age());      // 30
System.out.println(person);            // Person[name=Alice, age=30]
```

### Record with Custom Constructor

```java
public record Person(String name, int age) {
    // Compact constructor for validation
    public Person {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        name = name.trim();  // Can modify parameters
    }
    
    // Additional constructor
    public Person(String name) {
        this(name, 0);
    }
}
```

### Record with Methods

```java
public record Rectangle(double width, double height) {
    // Static field
    public static final Rectangle UNIT = new Rectangle(1, 1);
    
    // Instance method
    public double area() {
        return width * height;
    }
    
    // Static method
    public static Rectangle square(double side) {
        return new Rectangle(side, side);
    }
}
```

### Record Limitations

- Cannot extend other classes (implicitly extends Record)
- Cannot declare instance fields (only record components)
- Implicitly final (cannot be extended)
- Can implement interfaces

---

## Interview Quick Reference

### Comparison Table

| Feature | Regular Class | Enum | Record |
|---------|---------------|------|--------|
| Mutable | Yes | Depends | No |
| Inheritance | Yes | No | No |
| Constructor | Any | Private | Generated |
| equals/hashCode | Manual | Auto | Auto |
| Serializable | Optional | Yes | Yes |
| Instantiation | new | Fixed set | new |

### Common Interview Questions

**Q1: How to break Singleton pattern?**
1. Reflection - Use `setAccessible(true)` on constructor
2. Serialization - Deserialize creates new instance
3. Cloning - If `clone()` is not properly handled
4. Multiple ClassLoaders - Each can create instance

**Q2: How to prevent Singleton breaking?**
- Use Enum Singleton (handles all cases)
- Throw exception in constructor if instance exists
- Implement `readResolve()` for serialization

**Q3: Why is String immutable?**
- Security (used in class loading, network connections)
- Thread safety
- Caching (String pool)
- Hash code caching

**Q4: Enum vs Constants?**

| Enum | Constants (static final) |
|------|-------------------------|
| Type safe | Not type safe |
| Can have methods | Just values |
| Built-in iteration | Manual |
| Serializable | Need explicit |

**Q5: When to use Record?**
- Simple data carriers (DTOs)
- Immutable data
- When you need auto-generated equals/hashCode/toString
- Java 16+

---

## Next Steps

1. Run the examples in `examples/`
2. Take the quiz in `quiz.md`
3. Complete the exercises in `exercises/`
4. Move to Module 07: Interfaces and Abstraction
