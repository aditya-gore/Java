# Module 03: Control Flow

## Table of Contents
- [Introduction](#introduction)
- [Beginner Level](#beginner-level)
  - [Conditional Statements](#conditional-statements)
  - [Loops](#loops)
  - [Break and Continue](#break-and-continue)
- [Intermediate Level](#intermediate-level)
  - [Switch Statement](#switch-statement)
  - [Switch Expressions (Java 14+)](#switch-expressions-java-14)
  - [Nested Loops](#nested-loops)
- [Advanced Level](#advanced-level)
  - [Labeled Statements](#labeled-statements)
  - [Loop Optimization](#loop-optimization)
  - [Common Patterns](#common-patterns)
- [Interview Quick Reference](#interview-quick-reference)

---

## Introduction

Control flow statements determine the order in which statements are executed in a program. Understanding these fundamentals is essential for writing any Java program and is frequently tested in coding interviews.

---

## Beginner Level

### Conditional Statements

#### if Statement

```java
if (condition) {
    // executed if condition is true
}
```

#### if-else Statement

```java
if (condition) {
    // executed if condition is true
} else {
    // executed if condition is false
}
```

#### if-else-if Ladder

```java
if (condition1) {
    // executed if condition1 is true
} else if (condition2) {
    // executed if condition2 is true
} else if (condition3) {
    // executed if condition3 is true
} else {
    // executed if all conditions are false
}
```

#### Ternary Operator

```java
result = condition ? valueIfTrue : valueIfFalse;

// Example
int max = (a > b) ? a : b;
String status = (age >= 18) ? "Adult" : "Minor";
```

**Nested Ternary (use sparingly):**
```java
String grade = (score >= 90) ? "A" :
               (score >= 80) ? "B" :
               (score >= 70) ? "C" :
               (score >= 60) ? "D" : "F";
```

### Loops

#### for Loop

```java
for (initialization; condition; update) {
    // loop body
}

// Example
for (int i = 0; i < 5; i++) {
    System.out.println(i);  // 0, 1, 2, 3, 4
}
```

#### Enhanced for Loop (for-each)

```java
for (Type element : collection) {
    // use element
}

// Example
int[] numbers = {1, 2, 3, 4, 5};
for (int num : numbers) {
    System.out.println(num);
}
```

#### while Loop

```java
while (condition) {
    // loop body
}

// Example
int i = 0;
while (i < 5) {
    System.out.println(i);
    i++;
}
```

#### do-while Loop

```java
do {
    // loop body (executes at least once)
} while (condition);

// Example
int i = 0;
do {
    System.out.println(i);
    i++;
} while (i < 5);
```

**Key Difference:**
- `while` checks condition first (may never execute)
- `do-while` executes at least once, then checks condition

### Break and Continue

#### break Statement

Exits the loop immediately.

```java
for (int i = 0; i < 10; i++) {
    if (i == 5) {
        break;  // Exit loop when i is 5
    }
    System.out.println(i);  // Prints 0, 1, 2, 3, 4
}
```

#### continue Statement

Skips current iteration and continues to next.

```java
for (int i = 0; i < 10; i++) {
    if (i % 2 == 0) {
        continue;  // Skip even numbers
    }
    System.out.println(i);  // Prints 1, 3, 5, 7, 9
}
```

---

## Intermediate Level

### Switch Statement

Traditional switch statement:

```java
switch (expression) {
    case value1:
        // code
        break;
    case value2:
        // code
        break;
    case value3:
    case value4:
        // code for both value3 and value4
        break;
    default:
        // code if no match
}
```

**Valid types for switch:**
- `byte`, `short`, `int`, `char`
- `Byte`, `Short`, `Integer`, `Character` (wrappers)
- `String` (Java 7+)
- `enum` types

**Fall-through Behavior:**
```java
int day = 2;
switch (day) {
    case 1:
        System.out.println("Monday");
        // No break - falls through!
    case 2:
        System.out.println("Tuesday");
        break;
    default:
        System.out.println("Other");
}
// If day is 1, prints: Monday\nTuesday
// If day is 2, prints: Tuesday
```

### Switch Expressions (Java 14+)

Modern switch with arrow syntax:

```java
// Switch Expression (returns a value)
String dayType = switch (day) {
    case 1, 2, 3, 4, 5 -> "Weekday";
    case 6, 7 -> "Weekend";
    default -> "Invalid";
};

// With multiple statements (use yield to return value)
String result = switch (grade) {
    case 'A', 'B' -> {
        System.out.println("Great job!");
        yield "Pass";
    }
    case 'C', 'D' -> {
        System.out.println("You passed.");
        yield "Pass";
    }
    default -> {
        System.out.println("Better luck next time.");
        yield "Fail";
    }
};
```

**Benefits of Switch Expressions:**
1. No fall-through (no need for break)
2. Can return a value
3. Must be exhaustive (compiler checks)
4. Multiple labels per case

### Nested Loops

```java
// Multiplication table
for (int i = 1; i <= 10; i++) {
    for (int j = 1; j <= 10; j++) {
        System.out.printf("%4d", i * j);
    }
    System.out.println();
}

// Pattern: Right triangle
//   *
//   **
//   ***
for (int i = 1; i <= 5; i++) {
    for (int j = 1; j <= i; j++) {
        System.out.print("*");
    }
    System.out.println();
}
```

---

## Advanced Level

### Labeled Statements

Labels allow breaking/continuing outer loops from inner loops.

```java
// Labeled break
outer:
for (int i = 0; i < 5; i++) {
    for (int j = 0; j < 5; j++) {
        if (i * j > 6) {
            System.out.println("Breaking at i=" + i + ", j=" + j);
            break outer;  // Breaks both loops
        }
        System.out.print(i * j + " ");
    }
    System.out.println();
}

// Labeled continue
outer:
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
        if (j == 1) {
            continue outer;  // Continues outer loop
        }
        System.out.println("i=" + i + ", j=" + j);
    }
}
```

### Loop Optimization

**1. Move invariant code outside loops:**
```java
// BAD - calculates list.size() every iteration
for (int i = 0; i < list.size(); i++) {
    // ...
}

// GOOD - calculate once
int size = list.size();
for (int i = 0; i < size; i++) {
    // ...
}
```

**2. Use enhanced for-loop when index not needed:**
```java
// When you don't need the index
for (String item : items) {
    process(item);
}
```

**3. Avoid creating objects inside loops:**
```java
// BAD - creates new StringBuilder each iteration
for (int i = 0; i < 1000; i++) {
    StringBuilder sb = new StringBuilder();
    // ...
}

// GOOD - reuse StringBuilder
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 1000; i++) {
    sb.setLength(0);  // Clear instead of creating new
    // ...
}
```

### Common Patterns

**1. Finding element in array:**
```java
public static int findElement(int[] arr, int target) {
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == target) {
            return i;  // Found at index i
        }
    }
    return -1;  // Not found
}
```

**2. Counting occurrences:**
```java
public static int countOccurrences(int[] arr, int target) {
    int count = 0;
    for (int num : arr) {
        if (num == target) {
            count++;
        }
    }
    return count;
}
```

**3. Two-pointer technique:**
```java
// Check if array is palindrome
public static boolean isPalindrome(int[] arr) {
    int left = 0;
    int right = arr.length - 1;
    
    while (left < right) {
        if (arr[left] != arr[right]) {
            return false;
        }
        left++;
        right--;
    }
    return true;
}
```

**4. Pattern printing (common interview question):**
```java
// Pyramid pattern
//     *
//    ***
//   *****
//  *******
public static void printPyramid(int n) {
    for (int i = 1; i <= n; i++) {
        // Print spaces
        for (int j = 1; j <= n - i; j++) {
            System.out.print(" ");
        }
        // Print stars
        for (int k = 1; k <= 2 * i - 1; k++) {
            System.out.print("*");
        }
        System.out.println();
    }
}
```

---

## Interview Quick Reference

### Loop Comparison

| Feature | for | while | do-while | for-each |
|---------|-----|-------|----------|----------|
| Best for | Known iterations | Unknown iterations | Execute at least once | Collections |
| Can modify counter | Yes | Yes | Yes | No |
| Access index | Yes | Yes | Yes | No |
| Minimum executions | 0 | 0 | 1 | 0 |

### Common Interview Questions

**Q1: Difference between while and do-while?**
- `while`: Condition checked first, may execute 0 times
- `do-while`: Body executed first, guaranteed at least 1 execution

**Q2: Can switch use long type?**
No, `switch` doesn't support `long`, `float`, `double`, or `boolean`.

**Q3: What's the output?**
```java
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
        if (j == 1) break;
        System.out.print(j + " ");
    }
}
// Output: 0 0 0 (break only exits inner loop)
```

**Q4: Infinite loop examples:**
```java
for (;;) { }              // for loop
while (true) { }          // while loop
do { } while (true);      // do-while loop
```

**Q5: What's wrong with this code?**
```java
for (int i = 0; i < 10; i++);  // Empty body - ; is the loop body!
{
    System.out.println(i);  // ERROR: i not in scope
}
```

### Flowchart Reference

```
┌─────────────────────────────────────────────────────────────────────────┐
│                          Loop Flow                                       │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  FOR LOOP:                                                               │
│  ┌──────┐    ┌─────────┐    ┌────────────┐    ┌────────┐               │
│  │ Init │───→│ Check   │───→│ Execute    │───→│ Update │──┐            │
│  └──────┘    │Condition│    │ Body       │    │        │  │            │
│              └────┬────┘    └────────────┘    └────────┘  │            │
│                   │ false                                  │            │
│                   ↓                                        │            │
│              ┌────────┐                                    │            │
│              │  Exit  │←───────────────────────────────────┘            │
│              └────────┘                     (loop back)                  │
│                                                                          │
│  WHILE LOOP:                       DO-WHILE LOOP:                       │
│  ┌─────────┐                       ┌────────────┐                       │
│  │ Check   │                       │ Execute    │←──┐                   │
│  │Condition│                       │ Body       │   │                   │
│  └────┬────┘                       └─────┬──────┘   │                   │
│       │ true                             │          │                   │
│       ↓                                  ↓          │                   │
│  ┌────────────┐                    ┌─────────┐     │                   │
│  │ Execute    │──┐                 │ Check   │─────┘ true              │
│  │ Body       │  │                 │Condition│                         │
│  └────────────┘  │                 └────┬────┘                         │
│                  │                      │ false                         │
│                  │                      ↓                               │
│                  │                 ┌────────┐                           │
│                  └───────────────→ │  Exit  │                           │
│                   (loop back)      └────────┘                           │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

---

## Next Steps

1. Run the examples in `examples/`
2. Take the quiz in `quiz.md`
3. Complete the pattern printing exercises in `exercises/`
4. Move to Module 04: Methods and Constructors
