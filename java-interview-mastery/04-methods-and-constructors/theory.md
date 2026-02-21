# Module 04: Methods and Constructors

## Table of Contents
- [Introduction](#introduction)
- [Beginner Level](#beginner-level)
  - [Methods Basics](#methods-basics)
  - [Method Parameters](#method-parameters)
  - [Return Types](#return-types)
- [Intermediate Level](#intermediate-level)
  - [Method Overloading](#method-overloading)
  - [Varargs](#varargs)
  - [Static vs Instance Methods](#static-vs-instance-methods)
- [Advanced Level](#advanced-level)
  - [Constructors](#constructors)
  - [Constructor Chaining](#constructor-chaining)
  - [Copy Constructor](#copy-constructor)
  - [Pass by Value](#pass-by-value)
- [Interview Quick Reference](#interview-quick-reference)

---

## Introduction

Methods and constructors are fundamental building blocks of Java programs. Methods define the behavior of objects, while constructors initialize them. Understanding these concepts is crucial for object-oriented programming.

---

## Beginner Level

### Methods Basics

A method is a block of code that performs a specific task.

**Method Syntax:**
```java
accessModifier returnType methodName(parameterList) {
    // method body
    return value;  // if not void
}
```

**Example:**
```java
public class Calculator {
    
    // Method with return value
    public int add(int a, int b) {
        return a + b;
    }
    
    // Method without return value (void)
    public void printSum(int a, int b) {
        System.out.println("Sum: " + (a + b));
    }
}
```

**Method Components:**

```
┌─────────────────────────────────────────────────────────────────────────┐
│                         Method Anatomy                                   │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  public static int calculateSum(int a, int b) {                         │
│  ──────  ──────  ───  ────────────────────────                          │
│    │       │      │         │                                            │
│    │       │      │         └── Parameters (inputs)                     │
│    │       │      │                                                      │
│    │       │      └── Return Type (what it gives back)                  │
│    │       │                                                             │
│    │       └── Static (belongs to class, not instance)                  │
│    │                                                                     │
│    └── Access Modifier (who can call it)                                │
│                                                                          │
│      return a + b;  ← Method body (what it does)                        │
│  }                                                                       │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

### Method Parameters

**Formal Parameters vs Actual Arguments:**
```java
// Formal parameters (in method definition)
public void greet(String name, int times) {  // name, times are formal parameters
    for (int i = 0; i < times; i++) {
        System.out.println("Hello, " + name);
    }
}

// Actual arguments (when calling method)
greet("Alice", 3);  // "Alice", 3 are actual arguments
```

### Return Types

**void** - Returns nothing:
```java
public void printMessage(String msg) {
    System.out.println(msg);
    // No return statement needed (or use 'return;' to exit early)
}
```

**Primitive types** - Returns a primitive value:
```java
public int square(int n) {
    return n * n;
}
```

**Object types** - Returns an object reference:
```java
public String getFullName(String first, String last) {
    return first + " " + last;
}
```

**Multiple returns:**
```java
public int absoluteValue(int n) {
    if (n < 0) {
        return -n;  // Early return
    }
    return n;
}
```

---

## Intermediate Level

### Method Overloading

Method overloading allows multiple methods with the same name but different parameter lists.

```java
public class Printer {
    
    // Different number of parameters
    public void print(String msg) {
        System.out.println(msg);
    }
    
    public void print(String msg, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(msg);
        }
    }
    
    // Different parameter types
    public void print(int num) {
        System.out.println(num);
    }
    
    public void print(double num) {
        System.out.println(num);
    }
    
    // Different parameter order
    public void print(String msg, int num) {
        System.out.println(msg + ": " + num);
    }
    
    public void print(int num, String msg) {
        System.out.println(num + " - " + msg);
    }
}
```

**Rules for Overloading:**
```
┌─────────────────────────────────────────────────────────────────────────┐
│                     Method Overloading Rules                             │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  ✓ VALID ways to overload:                                              │
│    • Different number of parameters                                      │
│    • Different types of parameters                                       │
│    • Different order of parameters                                       │
│                                                                          │
│  ✗ INVALID (doesn't create overload):                                   │
│    • Different return type only                                         │
│    • Different parameter names only                                     │
│    • Different access modifiers only                                    │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

**Type Promotion in Overloading:**
```java
public void method(int a) { }
public void method(long a) { }

method(10);    // Calls method(int)
method(10L);   // Calls method(long)

// If only method(long) exists:
method(10);    // 10 is promoted to long
```

### Varargs

Variable arguments allow passing zero or more arguments.

```java
public class VarargsDemo {
    
    // Varargs syntax: type... name
    public int sum(int... numbers) {
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total;
    }
    
    public static void main(String[] args) {
        VarargsDemo demo = new VarargsDemo();
        
        System.out.println(demo.sum());           // 0 args: 0
        System.out.println(demo.sum(1));          // 1 arg: 1
        System.out.println(demo.sum(1, 2, 3));    // 3 args: 6
        System.out.println(demo.sum(1, 2, 3, 4, 5)); // 5 args: 15
    }
}
```

**Varargs Rules:**
1. Only ONE varargs parameter per method
2. Varargs must be the LAST parameter
3. Treated as an array inside the method

```java
// Valid
public void method(String prefix, int... numbers) { }

// Invalid - varargs not last
// public void method(int... numbers, String suffix) { }

// Invalid - multiple varargs
// public void method(int... nums, String... strs) { }
```

### Static vs Instance Methods

```
┌─────────────────────────────────────────────────────────────────────────┐
│                 Static vs Instance Methods                               │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  STATIC METHODS:                    INSTANCE METHODS:                   │
│  • Belong to class                  • Belong to object                  │
│  • Called via ClassName.method()    • Called via objectRef.method()     │
│  • Cannot access instance vars      • Can access instance vars          │
│  • Cannot use 'this'                • Can use 'this'                    │
│  • Loaded at class loading          • Requires object creation          │
│                                                                          │
│  Example:                           Example:                             │
│  Math.sqrt(25)                      obj.getName()                       │
│  Integer.parseInt("10")             list.add(item)                      │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

```java
public class Counter {
    private static int totalCount = 0;  // Shared across all instances
    private int instanceCount = 0;       // Each object has its own
    
    public Counter() {
        totalCount++;
        instanceCount++;
    }
    
    // Static method - can only access static members
    public static int getTotalCount() {
        return totalCount;
        // return instanceCount;  // ERROR! Cannot access instance var
    }
    
    // Instance method - can access both static and instance members
    public int getInstanceCount() {
        System.out.println("Total: " + totalCount);  // OK
        return instanceCount;
    }
}
```

---

## Advanced Level

### Constructors

A constructor is a special method that initializes objects.

**Constructor Properties:**
1. Same name as the class
2. No return type (not even void)
3. Called automatically when object is created
4. Can be overloaded

```java
public class Person {
    private String name;
    private int age;
    
    // Default constructor (no parameters)
    public Person() {
        this.name = "Unknown";
        this.age = 0;
    }
    
    // Parameterized constructor
    public Person(String name) {
        this.name = name;
        this.age = 0;
    }
    
    // Full parameterized constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

// Usage
Person p1 = new Person();              // Default: "Unknown", 0
Person p2 = new Person("Alice");       // Partial: "Alice", 0
Person p3 = new Person("Bob", 30);     // Full: "Bob", 30
```

**Default Constructor:**
- Java provides a default no-arg constructor if NO constructor is defined
- Once you define ANY constructor, the default is NOT provided

```java
class A {
    // No constructor defined - Java provides default
}

class B {
    public B(int x) { }  // Parameterized constructor
    // No default constructor provided!
}

A a = new A();      // OK - uses default constructor
B b = new B(10);    // OK
// B b2 = new B();  // ERROR! No default constructor
```

### Constructor Chaining

Constructors can call other constructors using `this()`.

```java
public class Employee {
    private String name;
    private String department;
    private double salary;
    
    // Most detailed constructor
    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
    
    // Chain to full constructor
    public Employee(String name, String department) {
        this(name, department, 50000.0);  // Default salary
    }
    
    // Chain to two-param constructor
    public Employee(String name) {
        this(name, "General");  // Default department
    }
    
    // Chain to one-param constructor
    public Employee() {
        this("New Employee");  // Default name
    }
}
```

**Rules for `this()`:**
1. Must be the FIRST statement in constructor
2. Can only call ONE constructor
3. Prevents code duplication

**Calling parent constructor with `super()`:**
```java
public class Manager extends Employee {
    private int teamSize;
    
    public Manager(String name, String department, double salary, int teamSize) {
        super(name, department, salary);  // Call parent constructor
        this.teamSize = teamSize;
    }
    
    public Manager(String name) {
        super(name);  // Call parent's one-param constructor
        this.teamSize = 0;
    }
}
```

### Copy Constructor

A constructor that creates a copy of an existing object.

```java
public class Address {
    private String street;
    private String city;
    
    public Address(String street, String city) {
        this.street = street;
        this.city = city;
    }
    
    // Copy constructor
    public Address(Address other) {
        this.street = other.street;
        this.city = other.city;
    }
}

public class Person {
    private String name;
    private Address address;
    
    public Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }
    
    // Copy constructor with deep copy
    public Person(Person other) {
        this.name = other.name;
        this.address = new Address(other.address);  // Deep copy
    }
}

// Usage
Address addr = new Address("123 Main St", "NYC");
Person original = new Person("Alice", addr);
Person copy = new Person(original);  // Creates independent copy
```

### Pass by Value

Java is ALWAYS pass by value!

```java
public class PassByValueDemo {
    
    public static void modifyPrimitive(int x) {
        x = 100;  // Only modifies local copy
    }
    
    public static void modifyReference(int[] arr) {
        arr[0] = 100;  // Modifies actual array (reference is copied, but points to same object)
    }
    
    public static void reassignReference(int[] arr) {
        arr = new int[]{100, 200};  // Only reassigns local reference
    }
    
    public static void main(String[] args) {
        // Primitives - value is copied
        int num = 10;
        modifyPrimitive(num);
        System.out.println(num);  // Still 10
        
        // References - reference is copied, but points to same object
        int[] array = {1, 2, 3};
        modifyReference(array);
        System.out.println(array[0]);  // Now 100
        
        // Reassigning reference doesn't affect original
        int[] array2 = {1, 2, 3};
        reassignReference(array2);
        System.out.println(array2[0]);  // Still 1
    }
}
```

```
┌─────────────────────────────────────────────────────────────────────────┐
│                    Pass by Value Illustration                            │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  PRIMITIVE:                                                              │
│  ┌──────────┐  copy   ┌──────────┐                                      │
│  │  num=10  │ ──────→ │  x=10    │                                      │
│  │ (caller) │         │ (method) │                                      │
│  └──────────┘         └──────────┘                                      │
│  Modifying x doesn't affect num                                         │
│                                                                          │
│  REFERENCE:                                                              │
│  ┌──────────┐  copy   ┌──────────┐                                      │
│  │arr=0x100 │ ──────→ │arr=0x100 │──┐                                   │
│  │ (caller) │         │ (method) │  │    ┌─────────────┐                │
│  └──────────┘         └──────────┘  └───→│ [1, 2, 3]   │                │
│                             │            │ (on heap)   │                │
│  Both point to same object ─┘            └─────────────┘                │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

---

## Interview Quick Reference

### Common Interview Questions

**Q1: Can we overload main() method?**
Yes, but only `public static void main(String[] args)` is called by JVM.

**Q2: Can constructor be private?**
Yes, used in Singleton pattern to prevent external instantiation.

**Q3: What's the difference between constructor and method?**

| Constructor | Method |
|-------------|--------|
| Same name as class | Any valid name |
| No return type | Must have return type |
| Called automatically | Called explicitly |
| Cannot be inherited | Can be inherited |
| Initializes object | Defines behavior |

**Q4: Can constructor be final, static, or abstract?**
No. Constructors cannot be final, static, or abstract.

**Q5: What happens if we write return in constructor?**
You can use `return;` (without value) to exit early, but cannot return a value.

**Q6: Can we have recursive constructor?**
No, it causes compile-time error (`this()` or `super()` must be first statement).

### Method Resolution

```
┌─────────────────────────────────────────────────────────────────────────┐
│                    Overload Resolution Priority                          │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  When calling: method(10)                                               │
│                                                                          │
│  1. Exact match:         method(int)     ← First priority               │
│  2. Widening primitive:  method(long)    ← If no int version            │
│  3. Autoboxing:          method(Integer) ← If no primitive version      │
│  4. Varargs:             method(int...)  ← Last resort                  │
│                                                                          │
│  Compiler chooses the most specific method available                    │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

---

## Next Steps

1. Run the examples in `examples/`
2. Take the quiz in `quiz.md`
3. Complete the exercises in `exercises/`
4. Move to Module 05: OOP Concepts
