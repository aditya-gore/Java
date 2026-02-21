# Module 07: Interfaces and Abstraction

## Table of Contents
- [Abstract Classes](#abstract-classes)
- [Interfaces](#interfaces)
- [Abstract Class vs Interface](#abstract-class-vs-interface)
- [Default Methods (Java 8+)](#default-methods-java-8)
- [Functional Interfaces](#functional-interfaces)
- [Marker Interfaces](#marker-interfaces)
- [Interview Quick Reference](#interview-quick-reference)

---

## Abstract Classes

An abstract class is a class that cannot be instantiated and may contain abstract methods.

```java
public abstract class Animal {
    protected String name;
    
    // Constructor (called by subclasses)
    public Animal(String name) {
        this.name = name;
    }
    
    // Abstract method - no body
    public abstract void makeSound();
    
    // Concrete method - has body
    public void sleep() {
        System.out.println(name + " is sleeping");
    }
}

public class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof!");
    }
}
```

**Key Points:**
- Cannot be instantiated directly
- Can have constructors
- Can have instance variables
- Can have both abstract and concrete methods
- Subclass must implement all abstract methods (or be abstract itself)

---

## Interfaces

An interface is a contract that defines what a class can do.

### Basic Interface (Pre-Java 8)

```java
public interface Drawable {
    // Constants (implicitly public static final)
    int DEFAULT_SIZE = 100;
    
    // Abstract method (implicitly public abstract)
    void draw();
    void resize(int width, int height);
}

public class Circle implements Drawable {
    @Override
    public void draw() {
        System.out.println("Drawing circle");
    }
    
    @Override
    public void resize(int width, int height) {
        System.out.println("Resizing circle");
    }
}
```

### Modern Interface (Java 8+)

```java
public interface Vehicle {
    // Abstract method
    void start();
    
    // Default method (Java 8+)
    default void stop() {
        System.out.println("Vehicle stopping");
    }
    
    // Static method (Java 8+)
    static int getWheelCount() {
        return 4;
    }
    
    // Private method (Java 9+)
    private void log(String message) {
        System.out.println("[Vehicle] " + message);
    }
}
```

### Multiple Interface Implementation

```java
interface Flyable {
    void fly();
}

interface Swimmable {
    void swim();
}

// A class can implement multiple interfaces
public class Duck implements Flyable, Swimmable {
    @Override
    public void fly() {
        System.out.println("Duck flying");
    }
    
    @Override
    public void swim() {
        System.out.println("Duck swimming");
    }
}
```

---

## Abstract Class vs Interface

```
┌─────────────────────────────────────────────────────────────────────────┐
│                 Abstract Class vs Interface                              │
├──────────────────────────┬──────────────────────────────────────────────┤
│     Abstract Class       │              Interface                        │
├──────────────────────────┼──────────────────────────────────────────────┤
│ Single inheritance       │ Multiple implementation                      │
│ Can have constructors    │ No constructors                              │
│ Can have instance vars   │ Only constants (public static final)         │
│ Any access modifier      │ public by default (Java 9+ allows private)   │
│ Can have final methods   │ Cannot (default methods can be overridden)   │
│ Partial abstraction      │ Full abstraction (before Java 8)             │
│ "IS-A" relationship      │ "CAN-DO" relationship                        │
│ extends keyword          │ implements keyword                           │
└──────────────────────────┴──────────────────────────────────────────────┘

WHEN TO USE WHAT:

Abstract Class:
✓ Share code among closely related classes
✓ Subclasses share common state or behavior
✓ Need non-static, non-final fields
✓ Need access modifiers other than public

Interface:
✓ Unrelated classes would implement it
✓ Specify behavior without caring about implementation
✓ Need multiple inheritance
✓ Define a contract/API
```

---

## Default Methods (Java 8+)

Default methods allow adding new methods to interfaces without breaking existing implementations.

```java
public interface Collection<E> {
    // Existing abstract methods
    int size();
    boolean add(E element);
    
    // Default method added in Java 8
    default boolean isEmpty() {
        return size() == 0;  // Default implementation
    }
    
    // Can be overridden
    default void printAll() {
        System.out.println("Printing all elements...");
    }
}
```

### Diamond Problem Resolution

```java
interface A {
    default void greet() {
        System.out.println("Hello from A");
    }
}

interface B {
    default void greet() {
        System.out.println("Hello from B");
    }
}

// Must resolve the conflict
class C implements A, B {
    @Override
    public void greet() {
        A.super.greet();  // Choose A's implementation
        // or B.super.greet();
        // or provide own implementation
    }
}
```

---

## Functional Interfaces

A functional interface has exactly ONE abstract method.

```java
@FunctionalInterface
public interface Calculator {
    int calculate(int a, int b);  // Single abstract method
    
    // Can have default methods
    default void printResult(int a, int b) {
        System.out.println("Result: " + calculate(a, b));
    }
    
    // Can have static methods
    static Calculator add() {
        return (a, b) -> a + b;
    }
}

// Usage with lambda
Calculator adder = (a, b) -> a + b;
Calculator multiplier = (a, b) -> a * b;

System.out.println(adder.calculate(5, 3));      // 8
System.out.println(multiplier.calculate(5, 3)); // 15
```

### Built-in Functional Interfaces

```java
// java.util.function package

// Function<T, R> - takes T, returns R
Function<String, Integer> length = s -> s.length();

// Predicate<T> - takes T, returns boolean
Predicate<Integer> isEven = n -> n % 2 == 0;

// Consumer<T> - takes T, returns nothing
Consumer<String> printer = s -> System.out.println(s);

// Supplier<T> - takes nothing, returns T
Supplier<Double> random = () -> Math.random();

// BiFunction<T, U, R> - takes T and U, returns R
BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
```

---

## Marker Interfaces

Marker interfaces have no methods - they "mark" a class as having a certain property.

```java
// Built-in marker interfaces
public interface Serializable {}    // Class can be serialized
public interface Cloneable {}       // Class can be cloned
public interface RandomAccess {}    // List supports fast random access

// Custom marker interface
public interface Deletable {}

public class Document implements Deletable {
    // No methods to implement
    // But now we can check: if (obj instanceof Deletable)
}
```

**Modern Alternative - Annotations:**
```java
@Retention(RetentionPolicy.RUNTIME)
public @interface Deletable {}

@Deletable
public class Document {}
```

---

## Interview Quick Reference

### Common Interview Questions

**Q1: Can interface have constructor?**
No. Interfaces cannot have constructors because they cannot be instantiated.

**Q2: Can interface have static methods?**
Yes (since Java 8). Static methods in interfaces must have a body.

**Q3: What is a functional interface?**
An interface with exactly one abstract method. Can be used with lambda expressions.

**Q4: Why use interface over abstract class?**
- Multiple inheritance
- Looser coupling
- Define contracts without implementation details

**Q5: What are default methods?**
Methods in interfaces with a default implementation (Java 8+). Added to allow interface evolution without breaking existing implementations.

**Q6: Can we have private methods in interface?**
Yes (since Java 9). Used to share code between default methods.

### Quick Reference Table

| Feature | Abstract Class | Interface (Java 8+) |
|---------|---------------|-------------------|
| Instantiate | No | No |
| Constructor | Yes | No |
| Instance variables | Yes | No (only constants) |
| Abstract methods | Yes | Yes |
| Concrete methods | Yes | Yes (default/static) |
| Access modifiers | Any | public (private in Java 9+) |
| Multiple inheritance | No | Yes |
| final methods | Yes | No |

---

## Next Steps

1. Run the examples in `examples/`
2. Take the quiz in `quiz.md`
3. Complete the exercises
4. Move to Module 08: Exception Handling
