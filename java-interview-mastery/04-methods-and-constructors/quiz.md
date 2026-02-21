# Module 04: Methods and Constructors - Quiz

Test your understanding of Java methods and constructors.

---

## Question 1

Which of the following is NOT a valid method overload?

```java
public void print(int x) { }
public void print(String x) { }
public int print(int x) { }  // Option A
public void print(int x, int y) { }
```

A) `public int print(int x) { }`  
B) `public void print(String x) { }`  
C) `public void print(int x, int y) { }`  
D) All are valid

<details>
<summary>Click to see answer</summary>

**Answer: A) `public int print(int x) { }`**

You cannot overload methods by return type only. `print(int x)` with return type `int` conflicts with `print(int x)` with return type `void` because they have identical parameter lists.

</details>

---

## Question 2

What is the output?

```java
public class Test {
    public void method(int x, long y) {
        System.out.println("int-long");
    }
    public void method(long x, int y) {
        System.out.println("long-int");
    }
    
    public static void main(String[] args) {
        Test t = new Test();
        t.method(10, 20);
    }
}
```

A) int-long  
B) long-int  
C) Compilation error (ambiguous)  
D) Runtime error

<details>
<summary>Click to see answer</summary>

**Answer: C) Compilation error (ambiguous)**

Both methods are equally applicable when called with two int arguments (both would require one widening conversion). The compiler cannot determine which one to call, resulting in an ambiguous method call error.

</details>

---

## Question 3

What is true about varargs?

A) You can have multiple varargs in a method  
B) Varargs must be the first parameter  
C) Varargs must be the last parameter  
D) Varargs cannot be used with other parameters

<details>
<summary>Click to see answer</summary>

**Answer: C) Varargs must be the last parameter**

A method can have only ONE varargs parameter, and it must be the last parameter.

Valid: `void method(String prefix, int... numbers)`
Invalid: `void method(int... numbers, String suffix)`

</details>

---

## Question 4

What happens when you don't define any constructor in a class?

A) Compilation error  
B) Java provides a default no-arg constructor  
C) The class cannot be instantiated  
D) Java provides a constructor with one parameter

<details>
<summary>Click to see answer</summary>

**Answer: B) Java provides a default no-arg constructor**

If no constructor is defined, Java automatically provides a default no-argument constructor. However, if you define ANY constructor, the default is no longer provided.

</details>

---

## Question 5

What is the output?

```java
public class Test {
    Test() {
        System.out.print("A ");
    }
    Test(int x) {
        this();
        System.out.print("B ");
    }
    public static void main(String[] args) {
        new Test(5);
    }
}
```

A) A B  
B) B A  
C) A  
D) B

<details>
<summary>Click to see answer</summary>

**Answer: A) A B**

`new Test(5)` calls `Test(int x)`, which first calls `this()` (the no-arg constructor), printing "A ", then continues to print "B ".

</details>

---

## Question 6

Which statement about constructors is FALSE?

A) Constructors can be private  
B) Constructors can be overloaded  
C) Constructors can have a return type  
D) Constructors are called automatically when object is created

<details>
<summary>Click to see answer</summary>

**Answer: C) Constructors can have a return type**

Constructors cannot have a return type (not even void). If you add a return type, it becomes a regular method, not a constructor.

</details>

---

## Question 7

What is the output?

```java
public class Test {
    static void modify(int x) {
        x = 100;
    }
    public static void main(String[] args) {
        int a = 10;
        modify(a);
        System.out.println(a);
    }
}
```

A) 100  
B) 10  
C) 0  
D) Compilation error

<details>
<summary>Click to see answer</summary>

**Answer: B) 10**

Java is pass-by-value for primitives. The method receives a copy of `a`, so modifying `x` inside the method doesn't affect the original `a`.

</details>

---

## Question 8

What is the output?

```java
public class Test {
    static void modify(int[] arr) {
        arr[0] = 100;
    }
    public static void main(String[] args) {
        int[] a = {10, 20, 30};
        modify(a);
        System.out.println(a[0]);
    }
}
```

A) 10  
B) 100  
C) 0  
D) Compilation error

<details>
<summary>Click to see answer</summary>

**Answer: B) 100**

For objects (including arrays), Java passes the reference by value. Both the original reference and the method parameter point to the same array object. Modifying the array through either reference affects the same object.

</details>

---

## Question 9

Which is the correct order of method resolution in overloading?

A) Autoboxing → Widening → Varargs  
B) Widening → Autoboxing → Varargs  
C) Exact match → Widening → Autoboxing → Varargs  
D) Varargs → Autoboxing → Widening

<details>
<summary>Click to see answer</summary>

**Answer: C) Exact match → Widening → Autoboxing → Varargs**

Java resolves overloaded methods in this order:
1. Exact match
2. Widening primitive conversion
3. Autoboxing/unboxing
4. Varargs

</details>

---

## Question 10

Can `this()` and `super()` both be used in the same constructor?

A) Yes, if `this()` comes first  
B) Yes, if `super()` comes first  
C) No, only one can be used  
D) Yes, they can be in any order

<details>
<summary>Click to see answer</summary>

**Answer: C) No, only one can be used**

Both `this()` and `super()` must be the first statement in a constructor. Since only one statement can be first, you can only use one of them. If you use `this()`, the chained constructor will eventually call `super()`.

</details>

---

## Question 11

What is the output?

```java
public class Test {
    public static void main(String[] args) {
        System.out.println(sum(1, 2, 3));
    }
    static int sum(int... numbers) {
        int total = 0;
        for (int n : numbers) total += n;
        return total;
    }
}
```

A) [1, 2, 3]  
B) 6  
C) 123  
D) Compilation error

<details>
<summary>Click to see answer</summary>

**Answer: B) 6**

Varargs are treated as an array inside the method. The enhanced for loop iterates through each element (1, 2, 3) and adds them: 1 + 2 + 3 = 6.

</details>

---

## Question 12

Which can be marked as `static`?

A) Constructor  
B) Instance variable  
C) Method  
D) Local variable

<details>
<summary>Click to see answer</summary>

**Answer: C) Method**

- Constructors cannot be static (they initialize instances)
- Instance variables can be static (becoming class variables)
- Methods can be static
- Local variables cannot be static

The question asks which CAN be marked static. Both B and C can, but "Method" (C) is the most commonly expected answer. Instance variables marked static become class variables, which is valid.

</details>

---

## Question 13

What is the output?

```java
class Parent {
    Parent() { System.out.print("P "); }
}
class Child extends Parent {
    Child() { System.out.print("C "); }
}
public class Test {
    public static void main(String[] args) {
        new Child();
    }
}
```

A) C P  
B) P C  
C) C  
D) P

<details>
<summary>Click to see answer</summary>

**Answer: B) P C**

When creating a Child object, the Parent constructor is called first (implicitly via `super()`), then the Child constructor. Parent prints "P ", then Child prints "C ".

</details>

---

## Question 14

Static methods can access:

A) Only static variables and methods  
B) Both static and instance variables  
C) Only instance variables  
D) Neither static nor instance variables

<details>
<summary>Click to see answer</summary>

**Answer: A) Only static variables and methods**

Static methods belong to the class, not to any instance. They cannot directly access instance variables or instance methods because there's no implicit `this` reference.

</details>

---

## Question 15

What happens if you write `void` as the return type of a constructor?

A) Compilation error  
B) It becomes a regular method, not a constructor  
C) Nothing, it's optional  
D) The constructor returns null

<details>
<summary>Click to see answer</summary>

**Answer: B) It becomes a regular method, not a constructor**

If you add any return type (including `void`) to a "constructor-like" declaration, it becomes a regular method with the same name as the class, not a constructor. This is valid Java but probably a mistake.

```java
class Test {
    void Test() { }  // This is a method, not a constructor!
}
```

</details>

---

## Score Interpretation

- **13-15 correct**: Excellent! Strong grasp of methods and constructors.
- **10-12 correct**: Good! Review constructor chaining and pass-by-value.
- **7-9 correct**: Fair. Focus on overloading rules and static concepts.
- **Below 7**: Re-study the theory and run the examples.

---

## Next Steps

1. Review any questions you got wrong
2. Complete the exercises in `exercises/`
3. Move to Module 05: OOP Concepts
