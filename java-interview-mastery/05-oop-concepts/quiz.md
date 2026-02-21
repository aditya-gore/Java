# Module 05: OOP Concepts - Quiz

Test your understanding of Object-Oriented Programming concepts.

---

## Question 1

Which of the following best describes Encapsulation?

A) Inheriting properties from a parent class  
B) Hiding internal details and exposing only necessary functionality  
C) Having multiple forms of the same method  
D) Defining abstract methods in a class

<details>
<summary>Click to see answer</summary>

**Answer: B) Hiding internal details and exposing only necessary functionality**

Encapsulation is about bundling data and methods together while restricting direct access to internal state. It's achieved using private fields and public getter/setter methods.

</details>

---

## Question 2

What is the output?

```java
class Parent {
    void show() { System.out.print("Parent "); }
}
class Child extends Parent {
    void show() { System.out.print("Child "); }
}
public class Test {
    public static void main(String[] args) {
        Parent obj = new Child();
        obj.show();
    }
}
```

A) Parent  
B) Child  
C) Parent Child  
D) Compilation error

<details>
<summary>Click to see answer</summary>

**Answer: B) Child**

This is runtime polymorphism. The reference type is Parent, but the actual object is Child. At runtime, JVM calls the overridden method in Child class.

</details>

---

## Question 3

Which type of polymorphism is method overloading?

A) Runtime polymorphism  
B) Compile-time polymorphism  
C) Dynamic polymorphism  
D) Late binding

<details>
<summary>Click to see answer</summary>

**Answer: B) Compile-time polymorphism**

Method overloading is resolved at compile time based on the method signature. It's also called static polymorphism or early binding.

Method overriding is runtime/dynamic polymorphism.

</details>

---

## Question 4

Can you override a static method?

A) Yes  
B) No, but it can be hidden  
C) Only if it's public  
D) Only in an abstract class

<details>
<summary>Click to see answer</summary>

**Answer: B) No, but it can be hidden**

Static methods belong to the class, not instances. They cannot be overridden but can be "hidden" - if a subclass defines a static method with the same signature, it hides the parent's static method rather than overriding it.

</details>

---

## Question 5

What is the output?

```java
class A {
    public void print() { System.out.print("A "); }
}
class B extends A {
    public void print() { System.out.print("B "); }
}
class C extends B {
    public void print() { System.out.print("C "); }
}
public class Test {
    public static void main(String[] args) {
        A obj = new C();
        obj.print();
    }
}
```

A) A  
B) B  
C) C  
D) A B C

<details>
<summary>Click to see answer</summary>

**Answer: C) C**

Runtime polymorphism always calls the most specific implementation. Even though the reference is type A, the actual object is C, so C's print() method is called.

</details>

---

## Question 6

Which relationship does "extends" represent?

A) HAS-A  
B) IS-A  
C) USES-A  
D) CONTAINS-A

<details>
<summary>Click to see answer</summary>

**Answer: B) IS-A**

`extends` creates an inheritance (IS-A) relationship.
- `class Dog extends Animal` means Dog IS-A Animal

HAS-A is composition (instance variable of another class type).

</details>

---

## Question 7

Can an abstract class have a constructor?

A) No, abstract classes cannot be instantiated  
B) Yes, and it's called when subclass objects are created  
C) Only if all methods are abstract  
D) Only private constructors

<details>
<summary>Click to see answer</summary>

**Answer: B) Yes, and it's called when subclass objects are created**

Abstract classes can have constructors. Even though you can't instantiate an abstract class directly, its constructor is called via `super()` when a subclass object is created.

</details>

---

## Question 8

What happens when you try to instantiate an abstract class?

A) Runtime exception  
B) Compilation error  
C) Creates an object with default values  
D) Creates an anonymous class

<details>
<summary>Click to see answer</summary>

**Answer: B) Compilation error**

Abstract classes cannot be instantiated directly. Attempting `new AbstractClass()` results in a compilation error.

You can only create instances of concrete subclasses that implement all abstract methods.

</details>

---

## Question 9

Which is NOT true about method overriding?

A) Method signature must be the same  
B) Access modifier can be more restrictive  
C) Return type can be covariant  
D) Cannot throw new checked exceptions

<details>
<summary>Click to see answer</summary>

**Answer: B) Access modifier can be more restrictive**

When overriding, the access modifier must be the same OR less restrictive (wider access), not more restrictive.

If parent has `protected`, child can have `protected` or `public`, but NOT `private` or default.

</details>

---

## Question 10

Which concept does this code demonstrate?

```java
class Calculator {
    int add(int a, int b) { return a + b; }
    double add(double a, double b) { return a + b; }
    int add(int a, int b, int c) { return a + b + c; }
}
```

A) Encapsulation  
B) Inheritance  
C) Polymorphism (Overloading)  
D) Abstraction

<details>
<summary>Click to see answer</summary>

**Answer: C) Polymorphism (Overloading)**

This demonstrates method overloading - compile-time polymorphism. Multiple methods have the same name but different parameter lists.

</details>

---

## Question 11

What is the "diamond problem" in OOP?

A) When a class has too many methods  
B) Ambiguity when inheriting from two classes with same method  
C) When a method returns multiple values  
D) When constructor chaining fails

<details>
<summary>Click to see answer</summary>

**Answer: B) Ambiguity when inheriting from two classes with same method**

The diamond problem occurs in multiple inheritance when a class inherits from two classes that have the same method. Java avoids this by not allowing multiple class inheritance.

With interfaces (Java 8+), if two interfaces have the same default method, the implementing class must explicitly override and choose one.

</details>

---

## Question 12

What is covariant return type?

A) A method returning different types based on parameters  
B) An overriding method returning a subtype of the original return type  
C) A method returning multiple values  
D) A generic return type

<details>
<summary>Click to see answer</summary>

**Answer: B) An overriding method returning a subtype of the original return type**

```java
class Parent { Animal getAnimal() { } }
class Child extends Parent { 
    @Override
    Dog getAnimal() { }  // Dog is subtype of Animal - valid covariant return
}
```

</details>

---

## Question 13

Which principle suggests "Favor composition over inheritance"?

A) Encapsulation principle  
B) Polymorphism principle  
C) Design principle for flexibility  
D) Abstraction principle

<details>
<summary>Click to see answer</summary>

**Answer: C) Design principle for flexibility**

"Favor composition over inheritance" is a design principle that recommends using HAS-A relationships (composition) over IS-A relationships (inheritance) when possible. Composition provides:
- More flexibility
- Looser coupling
- Easier testing
- Runtime behavior changes

</details>

---

## Question 14

Can a class extend multiple classes in Java?

A) Yes  
B) No  
C) Only abstract classes  
D) Only if they don't have methods

<details>
<summary>Click to see answer</summary>

**Answer: B) No**

Java does NOT support multiple class inheritance. A class can only extend one class.

However, a class can implement multiple interfaces:
```java
class MyClass extends OneParent implements Interface1, Interface2 { }
```

</details>

---

## Question 15

What is the output?

```java
class Parent {
    Parent() { System.out.print("P "); }
}
class Child extends Parent {
    Child() { System.out.print("C "); }
}
class GrandChild extends Child {
    GrandChild() { System.out.print("G "); }
}
public class Test {
    public static void main(String[] args) {
        new GrandChild();
    }
}
```

A) G C P  
B) P C G  
C) G  
D) P G

<details>
<summary>Click to see answer</summary>

**Answer: B) P C G**

Constructor chaining goes from top to bottom. When creating a GrandChild:
1. Parent constructor runs first (prints "P ")
2. Child constructor runs second (prints "C ")
3. GrandChild constructor runs last (prints "G ")

</details>

---

## Question 16

Which access modifier allows access only within the same package and subclasses?

A) public  
B) private  
C) protected  
D) default

<details>
<summary>Click to see answer</summary>

**Answer: C) protected**

`protected` allows access:
- Within the same class
- Within the same package
- In subclasses (even in different packages)

</details>

---

## Question 17

What does the `final` keyword prevent for a method?

A) Overloading  
B) Overriding  
C) Both overloading and overriding  
D) Neither

<details>
<summary>Click to see answer</summary>

**Answer: B) Overriding**

`final` methods cannot be overridden by subclasses.

`final` does NOT prevent overloading (you can still have methods with the same name but different parameters).

</details>

---

## Question 18

What is true about `super`?

A) It refers to the current object  
B) It refers to the immediate parent class  
C) It can be used in static methods  
D) It must be used to call any parent method

<details>
<summary>Click to see answer</summary>

**Answer: B) It refers to the immediate parent class**

`super` is used to:
- Call parent constructor: `super()`
- Access parent methods: `super.method()`
- Access parent fields: `super.field`

It cannot be used in static context.

</details>

---

## Question 19

Which is an example of HAS-A relationship?

A) `class Car extends Vehicle`  
B) `class Car { Engine engine; }`  
C) `class Car implements Drivable`  
D) `abstract class Car`

<details>
<summary>Click to see answer</summary>

**Answer: B) `class Car { Engine engine; }`**

HAS-A (composition) is when a class contains an instance of another class as a field. Car HAS-A Engine.

A is IS-A (inheritance)
C is implements (realization)
D is abstraction

</details>

---

## Question 20

What is binding in OOP?

A) Connecting a method call to its implementation  
B) Linking two classes together  
C) Creating object references  
D) Defining inheritance

<details>
<summary>Click to see answer</summary>

**Answer: A) Connecting a method call to its implementation**

Binding connects a method call to the method body:
- **Static/Early binding**: At compile time (overloading, private/static/final methods)
- **Dynamic/Late binding**: At runtime (overriding)

</details>

---

## Score Interpretation

- **18-20 correct**: Excellent! You have a strong grasp of OOP concepts.
- **14-17 correct**: Good! Review polymorphism and abstraction.
- **10-13 correct**: Fair. Focus on inheritance and method overriding rules.
- **Below 10**: Needs significant review. Re-study the theory carefully.

---

## Next Steps

1. Review any questions you got wrong
2. Complete the exercises in `exercises/`
3. Move to Module 06: Classes Deep Dive
