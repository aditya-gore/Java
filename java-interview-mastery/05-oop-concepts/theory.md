# Module 05: Object-Oriented Programming Concepts

## Table of Contents
- [Introduction](#introduction)
- [The Four Pillars of OOP](#the-four-pillars-of-oop)
- [Encapsulation](#encapsulation)
- [Inheritance](#inheritance)
- [Polymorphism](#polymorphism)
- [Abstraction](#abstraction)
- [Composition vs Inheritance](#composition-vs-inheritance)
- [Interview Quick Reference](#interview-quick-reference)

---

## Introduction

Object-Oriented Programming (OOP) is a programming paradigm based on the concept of "objects" that contain data and methods. Java is an object-oriented language, and understanding OOP concepts is essential for writing clean, maintainable code.

---

## The Four Pillars of OOP

```
┌─────────────────────────────────────────────────────────────────────────┐
│                     The Four Pillars of OOP                              │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  ┌───────────────┐  ┌───────────────┐  ┌───────────────┐  ┌───────────┐ │
│  │ ENCAPSULATION │  │  INHERITANCE  │  │ POLYMORPHISM  │  │ABSTRACTION│ │
│  │               │  │               │  │               │  │           │ │
│  │ Hide internal │  │ Acquire props │  │ Many forms    │  │ Hide      │ │
│  │ state, expose │  │ from parent   │  │ of same       │  │ complexity│ │
│  │ via methods   │  │ class         │  │ behavior      │  │ show      │ │
│  │               │  │               │  │               │  │ essential │ │
│  │ "Data Hiding" │  │ "IS-A"        │  │ "One name,    │  │ "What vs  │ │
│  │               │  │               │  │  many forms"  │  │  How"     │ │
│  └───────────────┘  └───────────────┘  └───────────────┘  └───────────┘ │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

---

## Encapsulation

Encapsulation is the bundling of data (variables) and methods that operate on that data within a single unit (class), while restricting direct access to some components.

### Key Concepts

1. **Data Hiding**: Keep fields private
2. **Getter/Setter Methods**: Control access to data
3. **Validation**: Validate data before setting

### Implementation

```java
public class Employee {
    // Private fields - hidden from outside
    private String name;
    private int age;
    private double salary;
    
    // Constructor
    public Employee(String name, int age, double salary) {
        this.name = name;
        setAge(age);      // Use setter for validation
        setSalary(salary);
    }
    
    // Getters - read access
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    public double getSalary() {
        return salary;
    }
    
    // Setters - write access with validation
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }
    
    public void setAge(int age) {
        if (age >= 18 && age <= 65) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Age must be between 18 and 65");
        }
    }
    
    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        }
    }
}
```

### Benefits of Encapsulation

1. **Control**: Control what values can be set
2. **Flexibility**: Change internal implementation without affecting users
3. **Security**: Hide sensitive data
4. **Maintainability**: Easier to maintain and debug

---

## Inheritance

Inheritance allows a class to inherit properties and methods from another class.

### Key Terms

- **Superclass/Parent**: The class being inherited from
- **Subclass/Child**: The class that inherits
- **extends**: Keyword to inherit from a class
- **IS-A relationship**: Subclass IS-A type of Superclass

### Types of Inheritance

```
┌─────────────────────────────────────────────────────────────────────────┐
│                      Types of Inheritance                                │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  1. SINGLE                 2. MULTILEVEL              3. HIERARCHICAL   │
│       ┌───┐                    ┌───┐                      ┌───┐         │
│       │ A │                    │ A │                      │ A │         │
│       └─┬─┘                    └─┬─┘                      └─┬─┘         │
│         │                       │                        ┌──┴──┐        │
│       ┌─┴─┐                   ┌─┴─┐                    ┌─┴─┐ ┌─┴─┐      │
│       │ B │                   │ B │                    │ B │ │ C │      │
│       └───┘                   └─┬─┘                    └───┘ └───┘      │
│                                 │                                        │
│                               ┌─┴─┐                                      │
│                               │ C │                                      │
│                               └───┘                                      │
│                                                                          │
│  ✗ MULTIPLE INHERITANCE (NOT supported with classes in Java)            │
│       ┌───┐ ┌───┐                                                       │
│       │ A │ │ B │              Java uses INTERFACES for this            │
│       └─┬─┘ └─┬─┘              pattern (a class can implement           │
│         └──┬──┘                multiple interfaces)                     │
│          ┌─┴─┐                                                          │
│          │ C │                                                          │
│          └───┘                                                          │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

### Implementation

```java
// Parent class
public class Animal {
    protected String name;
    
    public Animal(String name) {
        this.name = name;
    }
    
    public void eat() {
        System.out.println(name + " is eating");
    }
    
    public void sleep() {
        System.out.println(name + " is sleeping");
    }
}

// Child class - inherits from Animal
public class Dog extends Animal {
    private String breed;
    
    public Dog(String name, String breed) {
        super(name);  // Call parent constructor
        this.breed = breed;
    }
    
    // Additional method specific to Dog
    public void bark() {
        System.out.println(name + " is barking!");
    }
    
    // Override parent method
    @Override
    public void eat() {
        System.out.println(name + " the " + breed + " is eating dog food");
    }
}

// Usage
Dog dog = new Dog("Buddy", "Golden Retriever");
dog.eat();    // Overridden method
dog.sleep();  // Inherited from Animal
dog.bark();   // Dog-specific method
```

### The `super` Keyword

```java
public class Child extends Parent {
    
    public Child() {
        super();        // Call parent constructor (must be first line)
    }
    
    @Override
    public void method() {
        super.method(); // Call parent's method
        // Additional child behavior
    }
}
```

---

## Polymorphism

Polymorphism means "many forms". It allows objects to be treated as instances of their parent class.

### Types of Polymorphism

```
┌─────────────────────────────────────────────────────────────────────────┐
│                      Types of Polymorphism                               │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  1. COMPILE-TIME (Static)           2. RUNTIME (Dynamic)                │
│     Method Overloading                 Method Overriding                 │
│                                                                          │
│  • Same method name                 • Same method signature             │
│  • Different parameters             • Different implementation          │
│  • Same class                       • Parent-child relationship         │
│  • Resolved at compile time         • Resolved at runtime               │
│                                                                          │
│  class Calculator {                 class Animal {                      │
│    int add(int a, int b)              void sound() {                    │
│    double add(double a, double b)       print("Generic");               │
│    int add(int a, int b, int c)       }                                 │
│  }                                  }                                   │
│                                     class Dog extends Animal {          │
│                                       @Override                         │
│                                       void sound() {                    │
│                                         print("Bark");                  │
│                                       }                                 │
│                                     }                                   │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

### Runtime Polymorphism (Method Overriding)

```java
class Shape {
    public void draw() {
        System.out.println("Drawing a shape");
    }
    
    public double area() {
        return 0;
    }
}

class Circle extends Shape {
    private double radius;
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing a circle with radius " + radius);
    }
    
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double width, height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing rectangle " + width + "x" + height);
    }
    
    @Override
    public double area() {
        return width * height;
    }
}

// Polymorphism in action
public class Main {
    public static void main(String[] args) {
        // Parent reference, child objects
        Shape shape1 = new Circle(5);
        Shape shape2 = new Rectangle(4, 6);
        
        // Runtime polymorphism - correct method called based on actual object
        shape1.draw();  // "Drawing a circle with radius 5"
        shape2.draw();  // "Drawing rectangle 4x6"
        
        // Process different shapes uniformly
        Shape[] shapes = {new Circle(3), new Rectangle(2, 4), new Circle(5)};
        for (Shape s : shapes) {
            System.out.println("Area: " + s.area());
        }
    }
}
```

### Rules for Method Overriding

| Rule | Description |
|------|-------------|
| Same signature | Method name and parameters must match |
| IS-A relationship | Must be in parent-child relationship |
| Access modifier | Cannot be more restrictive |
| Return type | Same or covariant (subtype) |
| Exceptions | Cannot throw new/broader checked exceptions |
| static methods | Cannot be overridden (can be hidden) |
| final methods | Cannot be overridden |
| private methods | Cannot be overridden (not inherited) |

---

## Abstraction

Abstraction hides implementation details and shows only essential features.

### Achieved Through

1. **Abstract Classes**: Partial abstraction
2. **Interfaces**: Full abstraction

### Abstract Classes

```java
// Abstract class - cannot be instantiated
public abstract class Vehicle {
    protected String brand;
    
    public Vehicle(String brand) {
        this.brand = brand;
    }
    
    // Abstract method - no body, must be implemented by subclass
    public abstract void start();
    public abstract void stop();
    
    // Concrete method - has implementation
    public void displayBrand() {
        System.out.println("Brand: " + brand);
    }
}

// Concrete class - must implement all abstract methods
public class Car extends Vehicle {
    
    public Car(String brand) {
        super(brand);
    }
    
    @Override
    public void start() {
        System.out.println(brand + " car starting with key");
    }
    
    @Override
    public void stop() {
        System.out.println(brand + " car stopping");
    }
}

public class Motorcycle extends Vehicle {
    
    public Motorcycle(String brand) {
        super(brand);
    }
    
    @Override
    public void start() {
        System.out.println(brand + " motorcycle starting with kick");
    }
    
    @Override
    public void stop() {
        System.out.println(brand + " motorcycle stopping");
    }
}
```

### Key Points About Abstract Classes

- Cannot be instantiated directly
- Can have both abstract and concrete methods
- Can have constructors (called by subclasses)
- Can have instance variables
- A class that extends abstract class must implement all abstract methods (or be abstract itself)

---

## Composition vs Inheritance

### Inheritance (IS-A)

```java
class Car extends Vehicle { }  // Car IS-A Vehicle
```

### Composition (HAS-A)

```java
class Car {
    private Engine engine;     // Car HAS-A Engine
    private Wheel[] wheels;    // Car HAS-A set of Wheels
}
```

### When to Use What

```
┌─────────────────────────────────────────────────────────────────────────┐
│                   Composition vs Inheritance                             │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  INHERITANCE (IS-A):                 COMPOSITION (HAS-A):               │
│  Use when subclass IS truly         Use when class contains/uses        │
│  a type of parent                   another class                       │
│                                                                          │
│  ✓ Dog IS-A Animal                  ✓ Car HAS-A Engine                  │
│  ✓ Manager IS-A Employee            ✓ Person HAS-A Address              │
│  ✓ Circle IS-A Shape                ✓ Computer HAS-A Processor          │
│                                                                          │
│  PREFER COMPOSITION WHEN:                                               │
│  • You need more flexibility                                            │
│  • The relationship might change                                        │
│  • You want to reuse code without tight coupling                        │
│  • "Favor composition over inheritance" - Design principle              │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

### Composition Example

```java
// Engine class
class Engine {
    private int horsepower;
    
    public Engine(int horsepower) {
        this.horsepower = horsepower;
    }
    
    public void start() {
        System.out.println("Engine with " + horsepower + "HP starting");
    }
}

// Car uses composition
class Car {
    private Engine engine;  // HAS-A relationship
    private String model;
    
    public Car(String model, int horsepower) {
        this.model = model;
        this.engine = new Engine(horsepower);  // Composition
    }
    
    public void start() {
        System.out.println(model + " car starting");
        engine.start();  // Delegate to Engine
    }
}
```

---

## Interview Quick Reference

### Common Interview Questions

**Q1: What are the four pillars of OOP?**
Encapsulation, Inheritance, Polymorphism, Abstraction

**Q2: Difference between Overloading and Overriding?**

| Overloading | Overriding |
|-------------|------------|
| Same class | Parent-child classes |
| Different parameters | Same signature |
| Compile-time | Runtime |
| Return type can differ | Return type must be same/covariant |

**Q3: Can we override static methods?**
No. Static methods belong to the class, not instances. They can be hidden (redefined in subclass) but not overridden.

**Q4: Can we override private methods?**
No. Private methods are not inherited, so they cannot be overridden.

**Q5: What is the diamond problem?**
When a class inherits from two classes that have the same method, it's unclear which method to use. Java avoids this by not allowing multiple class inheritance (but allows multiple interface implementation with default methods resolved explicitly).

**Q6: Difference between abstract class and interface?**

| Abstract Class | Interface |
|----------------|-----------|
| Single inheritance | Multiple implementation |
| Can have constructors | No constructors |
| Can have instance variables | Only constants (public static final) |
| Can have any access modifier | Methods are public by default |
| Partial abstraction | Full abstraction (before Java 8) |

**Q7: What is covariant return type?**
Overriding method can return a subtype of the original return type.
```java
class Parent { Animal getAnimal() { } }
class Child extends Parent { Dog getAnimal() { } }  // Dog is subtype of Animal
```

### Quick Reference

```
ENCAPSULATION:    private fields + public getters/setters
INHERITANCE:      extends keyword, IS-A relationship  
POLYMORPHISM:     parent reference → child object
ABSTRACTION:      abstract classes & interfaces
COMPOSITION:      HAS-A relationship, "favor composition over inheritance"
```

---

## Next Steps

1. Run the examples in `examples/`
2. Take the quiz in `quiz.md`
3. Complete the exercises in `exercises/`
4. Move to Module 06: Classes Deep Dive
