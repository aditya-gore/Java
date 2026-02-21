# Module 01: Java Fundamentals - Quiz

Test your understanding of JVM, JRE, JDK, and Java fundamentals with these multiple-choice questions.

---

## Question 1

What does JVM stand for?

A) Java Virtual Memory  
B) Java Virtual Machine  
C) Java Variable Memory  
D) Java Verified Machine

<details>
<summary>Click to see answer</summary>

**Answer: B) Java Virtual Machine**

The JVM is an abstract computing machine that enables a computer to run Java programs. It interprets compiled Java bytecode and provides a runtime environment.

</details>

---

## Question 2

Which of the following correctly describes the relationship between JDK, JRE, and JVM?

A) JDK ⊃ JVM ⊃ JRE  
B) JVM ⊃ JRE ⊃ JDK  
C) JDK ⊃ JRE ⊃ JVM  
D) JRE ⊃ JDK ⊃ JVM

<details>
<summary>Click to see answer</summary>

**Answer: C) JDK ⊃ JRE ⊃ JVM**

JDK (Java Development Kit) contains JRE (Java Runtime Environment), which contains JVM (Java Virtual Machine).
- JDK = JRE + Development tools (javac, jar, etc.)
- JRE = JVM + Core libraries
- JVM = The execution engine

</details>

---

## Question 3

What file extension does Java bytecode have?

A) .java  
B) .byte  
C) .class  
D) .jvm

<details>
<summary>Click to see answer</summary>

**Answer: C) .class**

When you compile a `.java` file using `javac`, it produces a `.class` file containing bytecode that can be executed by the JVM.

</details>

---

## Question 4

Which component is responsible for compiling Java source code to bytecode?

A) JVM  
B) JRE  
C) javac (in JDK)  
D) java command

<details>
<summary>Click to see answer</summary>

**Answer: C) javac (in JDK)**

`javac` is the Java compiler included in the JDK. It compiles `.java` source files into `.class` bytecode files.

</details>

---

## Question 5

What is the magic number at the beginning of every valid Java class file?

A) 0xDEADBEEF  
B) 0xCAFEBABE  
C) 0xJAVAJAVA  
D) 0x00000000

<details>
<summary>Click to see answer</summary>

**Answer: B) 0xCAFEBABE**

Every valid Java class file starts with the magic number `0xCAFEBABE` (in hexadecimal). This is used by the JVM to verify that the file is a valid class file.

</details>

---

## Question 6

Which class loader loads the core Java classes like `java.lang.String`?

A) Application ClassLoader  
B) Extension ClassLoader  
C) Bootstrap ClassLoader  
D) Custom ClassLoader

<details>
<summary>Click to see answer</summary>

**Answer: C) Bootstrap ClassLoader**

The Bootstrap ClassLoader (also called Primordial ClassLoader) loads core Java classes from `rt.jar` (in Java 8) or modules (in Java 9+). It's implemented in native code and returns `null` when accessed through Java.

</details>

---

## Question 7

What will `String.class.getClassLoader()` return?

A) ApplicationClassLoader  
B) ExtensionClassLoader  
C) BootstrapClassLoader  
D) null

<details>
<summary>Click to see answer</summary>

**Answer: D) null**

`String` is a core Java class loaded by the Bootstrap ClassLoader. Since the Bootstrap ClassLoader is implemented in native code (C/C++), it returns `null` when accessed through Java.

</details>

---

## Question 8

What is the primary purpose of JIT compilation?

A) To compile Java source code to bytecode  
B) To compile bytecode to native machine code at runtime for better performance  
C) To verify bytecode before execution  
D) To load classes into memory

<details>
<summary>Click to see answer</summary>

**Answer: B) To compile bytecode to native machine code at runtime for better performance**

JIT (Just-In-Time) compilation is a technique where frequently executed bytecode ("hot spots") is compiled to native machine code at runtime, improving performance significantly compared to interpretation.

</details>

---

## Question 9

Which of the following is NOT a Runtime Data Area in JVM?

A) Method Area  
B) Heap  
C) Compiler Area  
D) Java Stack

<details>
<summary>Click to see answer</summary>

**Answer: C) Compiler Area**

The Runtime Data Areas in JVM are:
- Method Area (shared)
- Heap (shared)
- Java Stack (per thread)
- PC Register (per thread)
- Native Method Stack (per thread)

There is no "Compiler Area" - compilation is handled by the Execution Engine.

</details>

---

## Question 10

Where are Java objects stored in JVM memory?

A) Stack  
B) Heap  
C) Method Area  
D) PC Register

<details>
<summary>Click to see answer</summary>

**Answer: B) Heap**

All Java objects and arrays are stored in the Heap memory area. The Heap is shared among all threads and is where garbage collection occurs.

</details>

---

## Question 11

Which statement about Java's platform independence is TRUE?

A) JVM is platform independent  
B) Java source code is platform independent  
C) Java bytecode is platform independent  
D) Java compiler is platform independent

<details>
<summary>Click to see answer</summary>

**Answer: C) Java bytecode is platform independent**

Java bytecode (`.class` files) is platform independent. It can run on any platform that has a JVM. However, the JVM itself is platform-dependent (different implementations for Windows, Mac, Linux, etc.).

</details>

---

## Question 12

In the class loading delegation model, when a class is requested, what happens first?

A) The current class loader tries to load it  
B) The request is delegated to the parent class loader  
C) The Bootstrap ClassLoader is directly invoked  
D) The class is searched in the classpath

<details>
<summary>Click to see answer</summary>

**Answer: B) The request is delegated to the parent class loader**

Java uses a parent-delegation model. When a class loading request comes:
1. The current class loader delegates to its parent
2. The parent delegates to its parent (until Bootstrap)
3. If the parent can't load it, the child tries
4. This prevents class shadowing and ensures core classes are loaded by Bootstrap

</details>

---

## Question 13

Which command is used to view the bytecode of a compiled Java class?

A) javac -bytecode  
B) java -showbytecode  
C) javap -c  
D) jvm -decompile

<details>
<summary>Click to see answer</summary>

**Answer: C) javap -c**

`javap` is the Java disassembler. The `-c` flag shows the disassembled bytecode instructions. For more detailed output including the constant pool, use `javap -v`.

</details>

---

## Question 14

What happens during the "Verification" phase of class loading?

A) Static variables are initialized  
B) Memory is allocated for static variables  
C) Bytecode is checked for validity and security  
D) Symbolic references are resolved

<details>
<summary>Click to see answer</summary>

**Answer: C) Bytecode is checked for validity and security**

During verification, the JVM checks that:
- The bytecode is well-formed
- Type safety is maintained
- No stack overflow/underflow
- No illegal memory access
- The class file structure is valid

This ensures security and prevents malicious bytecode from running.

</details>

---

## Question 15

Which of the following will NOT trigger class loading?

A) Creating a new instance with `new`  
B) Accessing a static field  
C) Declaring a variable of that class type  
D) Using `Class.forName()`

<details>
<summary>Click to see answer</summary>

**Answer: C) Declaring a variable of that class type**

Simply declaring a variable doesn't trigger class loading:
```java
MyClass obj;  // No class loading happens here
obj = new MyClass();  // Class loading happens here
```

Class loading is triggered by:
- Creating an instance (`new`)
- Accessing a static member
- Calling a static method
- `Class.forName()`
- Initializing a subclass (loads parent first)

</details>

---

## Score Interpretation

- **13-15 correct**: Excellent! You have a strong understanding of Java fundamentals.
- **10-12 correct**: Good! Review the topics you missed.
- **7-9 correct**: Fair. Spend more time with the theory and examples.
- **Below 7**: Needs improvement. Re-read the theory and run the examples.

---

## Next Steps

1. Review any questions you got wrong
2. Complete the exercises in `exercises/`
3. Move to Module 02: Variables and Data Types
