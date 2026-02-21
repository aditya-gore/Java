# Module 03: Control Flow - Quiz

Test your understanding of Java control flow statements.

---

## Question 1

What is the output?

```java
for (int i = 0; i < 5; i++);
System.out.println(i);
```

A) 0 1 2 3 4  
B) 5  
C) Compilation error  
D) 4

<details>
<summary>Click to see answer</summary>

**Answer: C) Compilation error**

The semicolon after the for loop creates an empty loop body. After the loop, `i` is out of scope (declared in the for loop). The print statement cannot access `i`.

</details>

---

## Question 2

How many times will "Hello" be printed?

```java
int i = 0;
while (i < 5) {
    System.out.println("Hello");
}
```

A) 5 times  
B) 0 times  
C) Infinite times  
D) Compilation error

<details>
<summary>Click to see answer</summary>

**Answer: C) Infinite times**

The variable `i` is never incremented inside the loop, so the condition `i < 5` is always true. This creates an infinite loop.

</details>

---

## Question 3

What is the output?

```java
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
        if (j == 1) break;
        System.out.print(j + " ");
    }
}
```

A) 0 0 0  
B) 0 1 2 0 1 2 0 1 2  
C) 0  
D) 0 1 0 1 0 1

<details>
<summary>Click to see answer</summary>

**Answer: A) 0 0 0**

The `break` statement only exits the inner loop. When `j == 1`, it breaks out of the inner loop but the outer loop continues. So `j=0` is printed three times (once for each `i`).

</details>

---

## Question 4

Which data type CANNOT be used in a switch statement?

A) String  
B) int  
C) long  
D) enum

<details>
<summary>Click to see answer</summary>

**Answer: C) long**

Switch supports: `byte`, `short`, `int`, `char`, their wrapper classes, `String` (Java 7+), and `enum`.

`long`, `float`, `double`, and `boolean` are NOT supported in switch.

</details>

---

## Question 5

What is the output?

```java
int x = 10;
do {
    System.out.print(x + " ");
    x++;
} while (x < 10);
```

A) Nothing  
B) 10  
C) 10 11 12...  
D) Compilation error

<details>
<summary>Click to see answer</summary>

**Answer: B) 10**

A `do-while` loop executes the body at least once before checking the condition. So "10 " is printed, then x becomes 11, and since 11 < 10 is false, the loop exits.

</details>

---

## Question 6

What is the output?

```java
outer:
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
        if (j == 1) continue outer;
        System.out.print(i + "" + j + " ");
    }
}
```

A) 00 01 10 11 20 21  
B) 00 10 20  
C) 00 02 10 12 20 22  
D) 00 01 02 10 11 12 20 21 22

<details>
<summary>Click to see answer</summary>

**Answer: B) 00 10 20**

`continue outer` jumps to the next iteration of the outer loop. So when `j==1`, it skips the rest of the inner loop and continues with the next `i`. Only `j=0` is printed for each `i`.

</details>

---

## Question 7

What is true about the enhanced for loop?

A) You can modify the collection while iterating  
B) You can access the index directly  
C) It can iterate over arrays and Iterable collections  
D) It's faster than a regular for loop

<details>
<summary>Click to see answer</summary>

**Answer: C) It can iterate over arrays and Iterable collections**

The enhanced for loop:
- Cannot modify the collection (throws ConcurrentModificationException)
- Cannot access the index directly
- Works with arrays and anything implementing Iterable
- Performance is similar to regular for loop

</details>

---

## Question 8

What is the output?

```java
int sum = 0;
for (int i = 1; i <= 5; i++) {
    if (i % 2 == 0) continue;
    sum += i;
}
System.out.println(sum);
```

A) 6  
B) 9  
C) 15  
D) 0

<details>
<summary>Click to see answer</summary>

**Answer: B) 9**

The `continue` skips even numbers. Only odd numbers (1, 3, 5) are added:
1 + 3 + 5 = 9

</details>

---

## Question 9

What happens if you omit `break` in a switch case?

A) Compilation error  
B) Runtime error  
C) Fall-through to next case  
D) Switch exits immediately

<details>
<summary>Click to see answer</summary>

**Answer: C) Fall-through to next case**

Without `break`, execution continues to the next case (fall-through). This is sometimes intentional but often a bug.

```java
switch (x) {
    case 1: System.out.println("One");
    case 2: System.out.println("Two");  // Also executes if x is 1!
}
```

</details>

---

## Question 10

What is the output?

```java
String day = "MONDAY";
String result = switch (day) {
    case "SATURDAY", "SUNDAY" -> "Weekend";
    case "MONDAY" -> "Start of week";
    default -> "Weekday";
};
System.out.println(result);
```

A) Weekend  
B) Start of week  
C) Weekday  
D) Compilation error (Java 8)

<details>
<summary>Click to see answer</summary>

**Answer: B) Start of week (in Java 14+)**

This is a switch expression (Java 14+) using arrow syntax. No break needed, and it returns a value. If using Java 8-13, this would cause a compilation error.

</details>

---

## Score Interpretation

- **9-10 correct**: Excellent! You understand control flow well.
- **7-8 correct**: Good! Review labeled statements and switch.
- **5-6 correct**: Fair. Practice more with loops.
- **Below 5**: Study the theory again and run the examples.

---

## Next Steps

1. Review any questions you got wrong
2. Complete the pattern printing exercises
3. Move to Module 04: Methods and Constructors
