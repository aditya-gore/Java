# Module 02: Variables and Data Types - Quiz

Test your understanding of Java variables, data types, and related concepts.

---

## Question 1

How many primitive data types does Java have?

A) 6  
B) 7  
C) 8  
D) 9

<details>
<summary>Click to see answer</summary>

**Answer: C) 8**

Java has 8 primitive types:
- Integer: `byte`, `short`, `int`, `long`
- Floating-point: `float`, `double`
- Character: `char`
- Boolean: `boolean`

</details>

---

## Question 2

What is the default value of an instance variable of type `int`?

A) null  
B) 0  
C) undefined  
D) It must be initialized explicitly

<details>
<summary>Click to see answer</summary>

**Answer: B) 0**

Instance variables (non-static fields) get default values:
- Numeric types: 0 (or 0.0)
- boolean: false
- Object references: null

Local variables do NOT get default values and must be initialized.

</details>

---

## Question 3

What will this code print?

```java
Integer a = 100;
Integer b = 100;
System.out.println(a == b);
```

A) true  
B) false  
C) Compilation error  
D) Runtime exception

<details>
<summary>Click to see answer</summary>

**Answer: A) true**

Java caches Integer objects for values from -128 to 127. Since 100 is within this range, both `a` and `b` reference the same cached object, so `==` returns true.

For values outside this range (e.g., 128), `==` would return false.

</details>

---

## Question 4

What will this code print?

```java
Integer x = 200;
Integer y = 200;
System.out.println(x == y);
```

A) true  
B) false  
C) Compilation error  
D) Runtime exception

<details>
<summary>Click to see answer</summary>

**Answer: B) false**

200 is outside the Integer cache range (-128 to 127), so `x` and `y` are different objects. The `==` operator compares references, not values.

Always use `.equals()` for comparing wrapper objects!

</details>

---

## Question 5

Which conversion requires explicit casting?

A) int to long  
B) float to double  
C) double to int  
D) char to int

<details>
<summary>Click to see answer</summary>

**Answer: C) double to int**

Narrowing conversions (larger to smaller type) require explicit casting:
`int i = (int) 3.14;`

Widening conversions (smaller to larger type) are automatic:
- int → long
- float → double
- char → int

</details>

---

## Question 6

What is the output?

```java
String s1 = "Hello";
String s2 = "Hello";
String s3 = new String("Hello");
System.out.println(s1 == s2);
System.out.println(s1 == s3);
```

A) true, true  
B) false, false  
C) true, false  
D) false, true

<details>
<summary>Click to see answer</summary>

**Answer: C) true, false**

- `s1 == s2` is true because both reference the same String from the String Pool
- `s1 == s3` is false because `new String()` creates a new object on the heap

Use `.equals()` to compare String content.

</details>

---

## Question 7

What happens when you call `s.toUpperCase()` on a String?

A) The original string is modified  
B) A new String object is created and returned  
C) Nothing happens  
D) An exception is thrown

<details>
<summary>Click to see answer</summary>

**Answer: B) A new String object is created and returned**

Strings are immutable in Java. All String methods that appear to modify the string actually return a new String object. The original is unchanged.

```java
String s = "hello";
s.toUpperCase();      // Returns "HELLO", but s is still "hello"
s = s.toUpperCase();  // Now s is "HELLO"
```

</details>

---

## Question 8

Which is NOT a valid way to create an Integer object?

A) `Integer i = 100;`  
B) `Integer i = Integer.valueOf(100);`  
C) `Integer i = new Integer(100);`  
D) All are valid

<details>
<summary>Click to see answer</summary>

**Answer: C) new Integer(100) - Deprecated since Java 9**

While `new Integer(100)` compiles (for backward compatibility), it's deprecated since Java 9. Use:
- `Integer i = 100;` (autoboxing)
- `Integer i = Integer.valueOf(100);` (factory method)

The constructor bypasses the Integer cache and always creates a new object.

</details>

---

## Question 9

What is the result of `(byte) 130`?

A) 130  
B) -126  
C) 0  
D) Compilation error

<details>
<summary>Click to see answer</summary>

**Answer: B) -126**

`byte` range is -128 to 127. When 130 is cast to byte:
- 130 in binary: 10000010
- Interpreted as signed byte: -126

130 - 256 = -126 (overflow wraps around)

</details>

---

## Question 10

What is autoboxing?

A) Converting a wrapper object to primitive  
B) Converting a primitive to wrapper object automatically  
C) Casting between primitives  
D) Creating a new object

<details>
<summary>Click to see answer</summary>

**Answer: B) Converting a primitive to wrapper object automatically**

- **Autoboxing**: primitive → wrapper (e.g., `Integer i = 10;`)
- **Unboxing**: wrapper → primitive (e.g., `int x = integer;`)

Both happen automatically by the compiler.

</details>

---

## Question 11

Which is true about `String`, `StringBuilder`, and `StringBuffer`?

A) All three are immutable  
B) All three are thread-safe  
C) StringBuilder is not thread-safe  
D) String is mutable

<details>
<summary>Click to see answer</summary>

**Answer: C) StringBuilder is not thread-safe**

- `String`: Immutable, thread-safe (due to immutability)
- `StringBuilder`: Mutable, NOT thread-safe, faster
- `StringBuffer`: Mutable, thread-safe (synchronized), slower

Use StringBuilder for single-threaded scenarios, StringBuffer for multi-threaded.

</details>

---

## Question 12

What is the size of a `char` in Java?

A) 1 byte  
B) 2 bytes  
C) 4 bytes  
D) Platform dependent

<details>
<summary>Click to see answer</summary>

**Answer: B) 2 bytes**

Java uses Unicode for characters, so `char` is 2 bytes (16 bits), supporting characters from 0 to 65,535.

This is different from C/C++ where char is typically 1 byte.

</details>

---

## Question 13

What will happen?

```java
String str = null;
System.out.println(str.equals("test"));
```

A) Prints false  
B) Prints true  
C) NullPointerException  
D) Compilation error

<details>
<summary>Click to see answer</summary>

**Answer: C) NullPointerException**

Calling any method on a null reference throws NullPointerException.

Safe alternatives:
```java
"test".equals(str)           // false, no exception
Objects.equals(str, "test")  // false, no exception
```

</details>

---

## Question 14

Which statement about the `var` keyword (Java 10+) is FALSE?

A) It can be used for local variables  
B) It can be used for method parameters  
C) The variable must be initialized  
D) The type is inferred at compile time

<details>
<summary>Click to see answer</summary>

**Answer: B) It can be used for method parameters**

`var` can ONLY be used for local variables with initializers:
```java
var x = 10;           // OK
var list = new ArrayList<String>();  // OK
```

It CANNOT be used for:
- Method parameters
- Method return types
- Fields (instance/static variables)
- Variables without initializer

</details>

---

## Question 15

What is the output?

```java
double d = 5.5;
int i = (int) d;
System.out.println(i);
```

A) 5  
B) 6  
C) 5.5  
D) 5.0

<details>
<summary>Click to see answer</summary>

**Answer: A) 5**

Casting a double to int truncates (removes) the decimal part. It does NOT round.

- `(int) 5.1` → 5
- `(int) 5.9` → 5

For rounding, use `Math.round()`:
- `Math.round(5.5)` → 6

</details>

---

## Score Interpretation

- **13-15 correct**: Excellent! Strong understanding of Java types.
- **10-12 correct**: Good! Review wrapper classes and String pool.
- **7-9 correct**: Fair. Focus on casting and autoboxing.
- **Below 7**: Needs improvement. Re-study the theory.

---

## Next Steps

1. Review any questions you got wrong
2. Complete the exercises in `exercises/`
3. Move to Module 03: Control Flow
