# Module 02: Variables and Data Types

## Table of Contents
- [Introduction](#introduction)
- [Beginner Level](#beginner-level)
  - [Variables in Java](#variables-in-java)
  - [Primitive Data Types](#primitive-data-types)
  - [Reference Data Types](#reference-data-types)
- [Intermediate Level](#intermediate-level)
  - [Type Casting](#type-casting)
  - [Wrapper Classes](#wrapper-classes)
  - [Autoboxing and Unboxing](#autoboxing-and-unboxing)
- [Advanced Level](#advanced-level)
  - [String Pool and Immutability](#string-pool-and-immutability)
  - [Memory Allocation](#memory-allocation)
  - [var Keyword (Java 10+)](#var-keyword-java-10)
- [Interview Quick Reference](#interview-quick-reference)

---

## Introduction

Understanding variables and data types is fundamental to Java programming. Java is a statically-typed language, meaning every variable must be declared with a type before use. This module covers everything from primitive types to the String pool.

---

## Beginner Level

### Variables in Java

A variable is a named storage location in memory that holds a value.

**Variable Declaration:**
```java
dataType variableName;           // Declaration
variableName = value;            // Initialization
dataType variableName = value;   // Declaration + Initialization
```

**Types of Variables:**

```
┌─────────────────────────────────────────────────────────────────────────┐
│                        Types of Variables                                │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  1. LOCAL VARIABLES                                                      │
│     • Declared inside methods/blocks                                     │
│     • No default value (must initialize)                                 │
│     • Stored on Stack                                                    │
│     • Scope: Within the block                                            │
│                                                                          │
│  2. INSTANCE VARIABLES (Non-static fields)                              │
│     • Declared inside class, outside methods                            │
│     • Has default value                                                  │
│     • Stored on Heap (part of object)                                   │
│     • Scope: Throughout the class                                        │
│                                                                          │
│  3. STATIC VARIABLES (Class variables)                                  │
│     • Declared with 'static' keyword                                    │
│     • Shared among all instances                                        │
│     • Stored in Method Area                                             │
│     • Scope: Throughout the class                                        │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

**Example:**
```java
public class VariableTypes {
    // Static variable - shared across all objects
    static int staticVar = 100;
    
    // Instance variable - each object has its own copy
    int instanceVar = 50;
    
    public void method() {
        // Local variable - exists only within this method
        int localVar = 10;
    }
}
```

### Primitive Data Types

Java has **8 primitive data types** - they are not objects and hold actual values directly.

```
┌─────────────────────────────────────────────────────────────────────────┐
│                      Primitive Data Types                                │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  INTEGERS (Whole numbers)                                                │
│  ┌─────────┬───────┬─────────────────────────────────────────────────┐  │
│  │  Type   │ Size  │ Range                                           │  │
│  ├─────────┼───────┼─────────────────────────────────────────────────┤  │
│  │  byte   │ 1 byte│ -128 to 127                                     │  │
│  │  short  │ 2 byte│ -32,768 to 32,767                               │  │
│  │  int    │ 4 byte│ -2^31 to 2^31-1 (~2.1 billion)                  │  │
│  │  long   │ 8 byte│ -2^63 to 2^63-1                                 │  │
│  └─────────┴───────┴─────────────────────────────────────────────────┘  │
│                                                                          │
│  FLOATING POINT (Decimal numbers)                                        │
│  ┌─────────┬───────┬─────────────────────────────────────────────────┐  │
│  │  Type   │ Size  │ Precision                                       │  │
│  ├─────────┼───────┼─────────────────────────────────────────────────┤  │
│  │  float  │ 4 byte│ ~7 decimal digits                               │  │
│  │  double │ 8 byte│ ~15 decimal digits                              │  │
│  └─────────┴───────┴─────────────────────────────────────────────────┘  │
│                                                                          │
│  CHARACTER                                                               │
│  ┌─────────┬───────┬─────────────────────────────────────────────────┐  │
│  │  char   │ 2 byte│ Unicode character (0 to 65,535)                 │  │
│  └─────────┴───────┴─────────────────────────────────────────────────┘  │
│                                                                          │
│  BOOLEAN                                                                 │
│  ┌─────────┬───────┬─────────────────────────────────────────────────┐  │
│  │ boolean │ ~1 bit│ true or false                                   │  │
│  └─────────┴───────┴─────────────────────────────────────────────────┘  │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

**Default Values:**

| Type | Default Value |
|------|---------------|
| byte, short, int, long | 0 |
| float, double | 0.0 |
| char | '\u0000' (null character) |
| boolean | false |

**Literal Suffixes:**
```java
long bigNumber = 123456789L;    // L for long
float decimal = 3.14f;          // f for float
double pi = 3.14159;            // no suffix needed (default)
int hex = 0xFF;                 // hexadecimal
int binary = 0b1010;            // binary (Java 7+)
int underscored = 1_000_000;    // underscore for readability (Java 7+)
```

### Reference Data Types

Reference types store a reference (memory address) to an object on the heap.

**Reference Types:**
- Classes
- Arrays
- Interfaces
- Enums
- Strings

```
┌─────────────────────────────────────────────────────────────────────────┐
│             Primitive vs Reference Types                                 │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  PRIMITIVE:                        REFERENCE:                            │
│  ┌──────────────┐                 ┌──────────────┐     ┌──────────────┐ │
│  │   Stack      │                 │   Stack      │     │    Heap      │ │
│  │              │                 │              │     │              │ │
│  │  int x = 10  │                 │  ref ────────┼────→│   Object     │ │
│  │  ┌────────┐  │                 │  ┌────────┐  │     │  ┌────────┐  │ │
│  │  │   10   │  │                 │  │ 0x1234 │  │     │  │ data   │  │ │
│  │  └────────┘  │                 │  └────────┘  │     │  └────────┘  │ │
│  └──────────────┘                 └──────────────┘     └──────────────┘ │
│                                                                          │
│  • Stored directly on stack       • Reference on stack, object on heap  │
│  • Fixed size                     • Variable size                       │
│  • Pass by value (copy)           • Pass by value (reference copy)      │
│  • Cannot be null                 • Can be null                         │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

---

## Intermediate Level

### Type Casting

Type casting is converting one data type to another.

**Widening (Implicit) Casting:**
Automatic conversion from smaller to larger type.

```
byte → short → int → long → float → double
         ↑
        char
```

```java
int myInt = 100;
long myLong = myInt;      // Automatic (widening)
double myDouble = myInt;   // Automatic (widening)
```

**Narrowing (Explicit) Casting:**
Manual conversion from larger to smaller type. May lose data!

```java
double myDouble = 9.78;
int myInt = (int) myDouble;    // Manual casting - loses .78
System.out.println(myInt);      // Output: 9

long bigValue = 130;
byte smallValue = (byte) bigValue;  // Overflow!
System.out.println(smallValue);      // Output: -126 (wraps around)
```

**Casting Rules:**
```
┌─────────────────────────────────────────────────────────────────────────┐
│                        Casting Rules                                     │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  ✓ ALLOWED (Widening - no data loss):                                   │
│    byte → short → int → long → float → double                           │
│    char → int                                                            │
│                                                                          │
│  ⚠ ALLOWED with CAST (Narrowing - potential data loss):                 │
│    double → float → long → int → short → byte                           │
│    int → char                                                            │
│                                                                          │
│  ✗ NOT ALLOWED:                                                         │
│    boolean cannot be cast to any other type                             │
│    Any type cannot be cast to boolean                                   │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

### Wrapper Classes

Wrapper classes provide a way to use primitive types as objects.

| Primitive | Wrapper Class |
|-----------|---------------|
| byte | Byte |
| short | Short |
| int | Integer |
| long | Long |
| float | Float |
| double | Double |
| char | Character |
| boolean | Boolean |

**Why Wrapper Classes?**
1. Collections only work with objects
2. Provide utility methods (parsing, conversion)
3. Allow null values
4. Required for generics

**Useful Methods:**
```java
// Parsing strings
int i = Integer.parseInt("123");
double d = Double.parseDouble("3.14");

// Converting to strings
String s1 = Integer.toString(100);
String s2 = String.valueOf(100);

// Min/Max values
int max = Integer.MAX_VALUE;  // 2147483647
int min = Integer.MIN_VALUE;  // -2147483648

// Comparing
int result = Integer.compare(5, 10);  // returns -1

// Useful conversions
String binary = Integer.toBinaryString(10);  // "1010"
String hex = Integer.toHexString(255);       // "ff"
```

### Autoboxing and Unboxing

**Autoboxing:** Automatic conversion of primitive to wrapper.
**Unboxing:** Automatic conversion of wrapper to primitive.

```java
// Autoboxing (primitive → wrapper)
Integer obj = 100;  // Same as: Integer obj = Integer.valueOf(100);

// Unboxing (wrapper → primitive)
int primitive = obj;  // Same as: int primitive = obj.intValue();

// In collections
List<Integer> list = new ArrayList<>();
list.add(10);        // Autoboxing
int value = list.get(0);  // Unboxing
```

**Performance Consideration:**
```java
// BAD - creates many Integer objects
Integer sum = 0;
for (int i = 0; i < 1000; i++) {
    sum += i;  // Unbox, add, autobox on every iteration
}

// GOOD - use primitive
int sum = 0;
for (int i = 0; i < 1000; i++) {
    sum += i;
}
```

**Integer Cache (Tricky Interview Question!):**
```java
Integer a = 127;
Integer b = 127;
System.out.println(a == b);  // true (cached)

Integer c = 128;
Integer d = 128;
System.out.println(c == d);  // false (new objects)

// Always use equals() for object comparison!
System.out.println(c.equals(d));  // true
```

Java caches Integer objects from **-128 to 127** by default.

---

## Advanced Level

### String Pool and Immutability

**String Pool (String Intern Pool):**
A special memory region in the heap that stores string literals.

```
┌─────────────────────────────────────────────────────────────────────────┐
│                        String Pool                                       │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  String s1 = "Hello";                                                    │
│  String s2 = "Hello";                                                    │
│  String s3 = new String("Hello");                                       │
│                                                                          │
│  ┌──────────────────────────────────────────────────────────────────┐   │
│  │                          HEAP                                    │   │
│  │  ┌────────────────────────────────────────────────────────────┐  │   │
│  │  │              STRING POOL                                   │  │   │
│  │  │     ┌─────────────┐                                        │  │   │
│  │  │  s1 ───→│  "Hello"   │←─── s2                               │  │   │
│  │  │     └─────────────┘                                        │  │   │
│  │  └────────────────────────────────────────────────────────────┘  │   │
│  │                                                                   │   │
│  │     ┌─────────────┐                                               │   │
│  │  s3 ───→│  "Hello"   │  (Outside pool)                            │   │
│  │     └─────────────┘                                               │   │
│  └──────────────────────────────────────────────────────────────────┘   │
│                                                                          │
│  s1 == s2  →  true  (same reference)                                    │
│  s1 == s3  →  false (different objects)                                 │
│  s1.equals(s3)  →  true (same content)                                  │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

**String Immutability:**
Strings in Java are immutable - once created, they cannot be changed.

```java
String s = "Hello";
s.concat(" World");     // Creates new String, s is unchanged!
System.out.println(s);  // "Hello"

s = s.concat(" World"); // Reassign to get the new String
System.out.println(s);  // "Hello World"
```

**Why Strings are Immutable:**
1. **Security** - Strings are used in network connections, file paths, etc.
2. **Thread Safety** - Immutable objects are inherently thread-safe
3. **Caching** - String pool relies on immutability
4. **Hashcode Caching** - Hash can be calculated once and cached

**String vs StringBuilder vs StringBuffer:**

| Feature | String | StringBuilder | StringBuffer |
|---------|--------|---------------|--------------|
| Mutable | No | Yes | Yes |
| Thread-safe | Yes (immutable) | No | Yes (synchronized) |
| Performance | Slow for concat | Fast | Slower than SB |
| Use case | Few modifications | Single thread | Multi-thread |

```java
// String concatenation in loop (BAD)
String result = "";
for (int i = 0; i < 1000; i++) {
    result += i;  // Creates new String each time!
}

// StringBuilder (GOOD)
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 1000; i++) {
    sb.append(i);
}
String result = sb.toString();
```

### Memory Allocation

```
┌─────────────────────────────────────────────────────────────────────────┐
│                    Memory Allocation for Variables                       │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  public class Example {                                                  │
│      static int staticVar = 100;      // Method Area                    │
│      int instanceVar = 50;            // Heap (with object)             │
│                                                                          │
│      void method() {                                                     │
│          int localVar = 10;           // Stack                          │
│          String str = "Hello";        // ref: Stack, object: Pool       │
│          String str2 = new String();  // ref: Stack, object: Heap       │
│          int[] arr = new int[5];      // ref: Stack, array: Heap        │
│      }                                                                   │
│  }                                                                       │
│                                                                          │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────────────────────┐  │
│  │ Method Area │  │    Stack    │  │             Heap                │  │
│  ├─────────────┤  ├─────────────┤  ├─────────────────────────────────┤  │
│  │ staticVar   │  │ localVar=10 │  │ Example object (instanceVar=50)│  │
│  │ = 100       │  │ str → ───────┼──┼→ String Pool: "Hello"          │  │
│  │             │  │ str2 → ──────┼──┼→ String object                 │  │
│  │             │  │ arr → ───────┼──┼→ int[5] array                  │  │
│  └─────────────┘  └─────────────┘  └─────────────────────────────────┘  │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

### var Keyword (Java 10+)

Local variable type inference - the compiler infers the type.

```java
// Instead of:
String message = "Hello";
ArrayList<String> list = new ArrayList<String>();

// You can write:
var message = "Hello";          // Inferred as String
var list = new ArrayList<String>();  // Inferred as ArrayList<String>
```

**Rules for var:**
1. Only for local variables (not fields, parameters, or return types)
2. Must be initialized at declaration
3. Cannot be initialized to null
4. Cannot be used with lambda expressions without explicit type

```java
var x = 10;           // OK - inferred as int
var y;                // ERROR - must initialize
var z = null;         // ERROR - cannot infer from null
var list = new ArrayList<>();  // OK - inferred as ArrayList<Object>

// Use explicit type for clarity
var list = new ArrayList<String>();  // Better - ArrayList<String>
```

---

## Interview Quick Reference

### Common Interview Questions

**Q1: What's the difference between == and equals()?**
- `==` compares references (memory addresses) for objects
- `==` compares values for primitives
- `equals()` compares content (if properly overridden)

**Q2: Why is String immutable?**
- Security (used in sensitive operations)
- Thread safety (no synchronization needed)
- Hashcode caching
- String pool optimization

**Q3: What is autoboxing?**
- Automatic conversion of primitive to wrapper class
- Example: `Integer i = 10;` (int to Integer)

**Q4: What will this print?**
```java
Integer a = 100;
Integer b = 100;
Integer c = 200;
Integer d = 200;
System.out.println(a == b);  // true (cached -128 to 127)
System.out.println(c == d);  // false (new objects)
```

**Q5: Difference between String, StringBuilder, StringBuffer?**
- String: Immutable
- StringBuilder: Mutable, not thread-safe, faster
- StringBuffer: Mutable, thread-safe (synchronized)

### Memory Cheat Sheet

| What | Where |
|------|-------|
| Local primitives | Stack |
| Local references | Stack (reference), Heap (object) |
| Instance variables | Heap (part of object) |
| Static variables | Method Area |
| String literals | String Pool (in Heap) |
| Objects from `new` | Heap |

---

## Next Steps

1. Run the examples in `examples/`
2. Take the quiz in `quiz.md`
3. Complete the exercises in `exercises/`
4. Move to Module 03: Control Flow
