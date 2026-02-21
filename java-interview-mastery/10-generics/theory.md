# Module 10: Generics

## Table of Contents
- [Introduction to Generics](#introduction-to-generics)
- [Generic Classes](#generic-classes)
- [Generic Methods](#generic-methods)
- [Bounded Type Parameters](#bounded-type-parameters)
- [Wildcards](#wildcards)
- [Type Erasure](#type-erasure)
- [Interview Quick Reference](#interview-quick-reference)

---

## Introduction to Generics

Generics enable type-safe collections and methods at compile time.

```java
// Without generics (raw type) - not type-safe
List list = new ArrayList();
list.add("Hello");
list.add(123);  // No compile error
String s = (String) list.get(1);  // Runtime ClassCastException!

// With generics - type-safe
List<String> list = new ArrayList<>();
list.add("Hello");
// list.add(123);  // Compile error!
String s = list.get(0);  // No cast needed
```

---

## Generic Classes

```java
public class Box<T> {
    private T content;
    
    public void set(T content) {
        this.content = content;
    }
    
    public T get() {
        return content;
    }
}

// Usage
Box<String> stringBox = new Box<>();
stringBox.set("Hello");
String s = stringBox.get();

Box<Integer> intBox = new Box<>();
intBox.set(123);
Integer i = intBox.get();
```

### Multiple Type Parameters
```java
public class Pair<K, V> {
    private K key;
    private V value;
    
    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }
    
    public K getKey() { return key; }
    public V getValue() { return value; }
}

Pair<String, Integer> pair = new Pair<>("Age", 25);
```

---

## Generic Methods

```java
public class Utility {
    // Generic method
    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
    
    // Generic method with return type
    public static <T> T getFirst(List<T> list) {
        return list.isEmpty() ? null : list.get(0);
    }
    
    // Multiple type parameters
    public static <K, V> boolean compare(Pair<K, V> p1, Pair<K, V> p2) {
        return p1.getKey().equals(p2.getKey()) &&
               p1.getValue().equals(p2.getValue());
    }
}

// Usage
Integer[] nums = {1, 2, 3};
String[] names = {"A", "B", "C"};
Utility.printArray(nums);    // Type inferred as Integer
Utility.printArray(names);   // Type inferred as String
```

---

## Bounded Type Parameters

### Upper Bound (extends)
```java
// T must be Number or its subclass
public class Calculator<T extends Number> {
    private T number;
    
    public Calculator(T number) {
        this.number = number;
    }
    
    public double getDouble() {
        return number.doubleValue();  // Can use Number methods
    }
}

Calculator<Integer> intCalc = new Calculator<>(10);
Calculator<Double> doubleCalc = new Calculator<>(10.5);
// Calculator<String> strCalc = new Calculator<>("10");  // Error!
```

### Multiple Bounds
```java
// T must implement both Comparable and Serializable
public class SortedBox<T extends Comparable<T> & Serializable> {
    private T value;
    // ...
}
```

---

## Wildcards

### Unbounded Wildcard (?)
```java
public void printList(List<?> list) {
    for (Object obj : list) {
        System.out.println(obj);
    }
}

// Can accept any List
printList(new ArrayList<String>());
printList(new ArrayList<Integer>());
```

### Upper Bounded Wildcard (? extends)
```java
// Can read but not add
public double sum(List<? extends Number> list) {
    double sum = 0;
    for (Number n : list) {
        sum += n.doubleValue();
    }
    return sum;
}

sum(new ArrayList<Integer>());
sum(new ArrayList<Double>());
```

### Lower Bounded Wildcard (? super)
```java
// Can add but limited reading
public void addNumbers(List<? super Integer> list) {
    list.add(1);
    list.add(2);
}

addNumbers(new ArrayList<Integer>());
addNumbers(new ArrayList<Number>());
addNumbers(new ArrayList<Object>());
```

### PECS Principle
**P**roducer **E**xtends, **C**onsumer **S**uper

```
┌─────────────────────────────────────────────────────────────────────────┐
│                           PECS Principle                                 │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  If you only GET values from collection:                                │
│  → Use <? extends T> (Producer Extends)                                 │
│  → Collection produces values for you                                   │
│                                                                          │
│  If you only PUT values into collection:                                │
│  → Use <? super T> (Consumer Super)                                     │
│  → Collection consumes values from you                                  │
│                                                                          │
│  If you both GET and PUT:                                               │
│  → Use exact type <T>                                                   │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

---

## Type Erasure

Generics exist only at compile time. At runtime, generic types are erased.

```java
// At compile time
List<String> stringList = new ArrayList<>();
List<Integer> intList = new ArrayList<>();

// At runtime (after type erasure)
List stringList = new ArrayList();  // Raw type
List intList = new ArrayList();     // Same!

// This is why:
stringList.getClass() == intList.getClass()  // true
```

### Effects of Type Erasure
```java
// Cannot do at runtime:
if (obj instanceof List<String>) { }  // Error
T[] array = new T[10];                 // Error
static T value;                        // Error

// Can do:
if (obj instanceof List<?>) { }        // OK (unbounded)
```

---

## Interview Quick Reference

### Common Questions

**Q1: What is type erasure?**
Generic type information is removed at runtime. `List<String>` becomes `List<Object>`.

**Q2: Can we use primitives with generics?**
No. Use wrapper classes: `List<Integer>` not `List<int>`.

**Q3: Difference between `<?>` and `<Object>`?**
- `List<?>`: Any type, read-only (can't add)
- `List<Object>`: Only exactly Object type

**Q4: What is PECS?**
Producer Extends, Consumer Super - guideline for wildcard usage.

**Q5: Can we create generic arrays?**
Not directly. `new T[10]` is not allowed. Use `(T[]) new Object[10]` or `Array.newInstance()`.

### Wildcard Summary

| Wildcard | Read | Write | Use Case |
|----------|------|-------|----------|
| `<?>` | Object | No | Unknown type |
| `<? extends T>` | T | No | Read only |
| `<? super T>` | Object | T | Write only |

---

## Next Steps

1. Run the examples
2. Take the quiz
3. Move to Module 11: Memory Management
