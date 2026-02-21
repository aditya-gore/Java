# Module 06: Classes Deep Dive - Quiz

Test your understanding of special class types in Java.

---

## Question 1

Which is NOT a requirement for making a class immutable?

A) Make the class final  
B) Make all fields private and final  
C) Don't provide setters  
D) Use static methods only

<details>
<summary>Click to see answer</summary>

**Answer: D) Use static methods only**

Immutable class requirements:
- Class should be final
- Fields should be private and final
- No setter methods
- Deep copy mutable objects
- Return copies of mutable objects in getters

Static methods are not related to immutability.

</details>

---

## Question 2

What is the best way to create a Singleton in Java?

A) Basic lazy initialization  
B) Synchronized getInstance()  
C) Double-checked locking  
D) Enum Singleton

<details>
<summary>Click to see answer</summary>

**Answer: D) Enum Singleton**

Enum Singleton is considered the best approach because:
- Thread-safe by default
- Serialization-safe
- Reflection-safe
- Simple implementation

</details>

---

## Question 3

Which nested class type can access the outer class instance members directly?

A) Static nested class  
B) Inner class  
C) Both  
D) Neither

<details>
<summary>Click to see answer</summary>

**Answer: B) Inner class**

Inner (non-static nested) classes have an implicit reference to the outer class instance and can access all its members including private ones.

Static nested classes can only access static members of the outer class.

</details>

---

## Question 4

What does an enum implicitly extend?

A) Object  
B) Enum class  
C) Comparable  
D) Serializable

<details>
<summary>Click to see answer</summary>

**Answer: B) java.lang.Enum class**

All enums implicitly extend `java.lang.Enum`. This is why enums cannot extend other classes. They can implement interfaces though.

</details>

---

## Question 5

What is generated automatically for a Record in Java 16+?

A) Only constructor  
B) Constructor, getters, equals, hashCode, toString  
C) Constructor and setters  
D) Just equals and hashCode

<details>
<summary>Click to see answer</summary>

**Answer: B) Constructor, getters, equals, hashCode, toString**

Records automatically generate:
- All-args constructor
- Getter methods (componentName())
- equals() based on all components
- hashCode() based on all components
- toString() with all components

</details>

---

## Question 6

Can enum constructors be public?

A) Yes  
B) No, they must be private  
C) Only if the enum has no values  
D) Only package-private

<details>
<summary>Click to see answer</summary>

**Answer: B) No, they must be private**

Enum constructors are implicitly private. You cannot create enum instances with `new` - they are fixed at compile time.

</details>

---

## Question 7

How do you access the outer class reference from an inner class?

A) `outer.this`  
B) `OuterClass.this`  
C) `this.outer`  
D) `super`

<details>
<summary>Click to see answer</summary>

**Answer: B) `OuterClass.this`**

To access the outer class instance from an inner class, use `OuterClassName.this`.

```java
class Outer {
    class Inner {
        void method() {
            Outer.this.someMethod();  // Access outer
        }
    }
}
```

</details>

---

## Question 8

Which statement about Records is FALSE?

A) Records are implicitly final  
B) Records can implement interfaces  
C) Records can extend other classes  
D) Records have private final fields

<details>
<summary>Click to see answer</summary>

**Answer: C) Records can extend other classes**

Records cannot extend other classes because they implicitly extend `java.lang.Record`. They can implement interfaces.

</details>

---

## Question 9

What breaks the Singleton pattern?

A) Making getInstance() synchronized  
B) Using reflection to access private constructor  
C) Using volatile keyword  
D) Making the class final

<details>
<summary>Click to see answer</summary>

**Answer: B) Using reflection to access private constructor**

Reflection can be used to access private constructors and create new instances, breaking the Singleton pattern. 

Other ways to break: Serialization/deserialization, Cloning, Multiple classloaders.

</details>

---

## Question 10

What is a Java Bean requirement?

A) Must have all static methods  
B) Must have a public no-arg constructor  
C) Must be abstract  
D) Must be immutable

<details>
<summary>Click to see answer</summary>

**Answer: B) Must have a public no-arg constructor**

Java Bean conventions:
- Private fields
- Public no-arg constructor
- Public getters and setters
- Implements Serializable (recommended)

</details>

---

## Score Interpretation

- **9-10 correct**: Excellent! You understand special class types well.
- **7-8 correct**: Good! Review Singleton and nested classes.
- **5-6 correct**: Fair. Study immutability and enums more.
- **Below 5**: Re-read the theory and run examples.

---

## Next Steps

1. Complete the exercises
2. Move to Module 07: Interfaces and Abstraction
