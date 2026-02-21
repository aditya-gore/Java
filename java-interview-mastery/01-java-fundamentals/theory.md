# Module 01: Java Fundamentals

## Table of Contents

- [Introduction](#introduction)
- [Beginner Level](#beginner-level)
  - [What is Java?](#what-is-java)
  - [JDK, JRE, and JVM](#jdk-jre-and-jvm)
  - [Platform Independence](#platform-independence)
- [Intermediate Level](#intermediate-level)
  - [Java Compilation Process](#java-compilation-process)
  - [JVM Architecture](#jvm-architecture)
  - [Class Loading](#class-loading)
- [Advanced Level](#advanced-level)
  - [JIT Compilation](#jit-compilation)
  - [Bytecode Deep Dive](#bytecode-deep-dive)
  - [Class Loading Mechanism](#class-loading-mechanism)
- [Interview Quick Reference](#interview-quick-reference)

---

## Introduction

Java is one of the most widely used programming languages in the world, powering everything from enterprise applications to Android apps. Understanding Java's core architecture is essential for any Java developer and is frequently tested in interviews.

---

## Beginner Level

### What is Java?

Java is a **high-level, class-based, object-oriented** programming language designed to have as few implementation dependencies as possible. It was developed by **James Gosling** at Sun Microsystems (now Oracle) and released in 1995.

**Key Characteristics:**

- **Simple** - Easy to learn, especially if you know C/C++
- **Object-Oriented** - Everything is an object (except primitives)
- **Platform Independent** - Write Once, Run Anywhere (WORA)
- **Secure** - No explicit pointers, bytecode verification
- **Robust** - Strong memory management, exception handling
- **Multithreaded** - Built-in support for concurrent programming

### JDK, JRE, and JVM

Understanding the relationship between JDK, JRE, and JVM is fundamental and a very common interview question.

```
┌─────────────────────────────────────────────────────────────┐
│                         JDK                                 │
│  (Java Development Kit)                                     │
│  ┌───────────────────────────────────────────────────────┐  │
│  │                       JRE                             │  │
│  │  (Java Runtime Environment)                           │  │
│  │  ┌─────────────────────────────────────────────────┐  │  │
│  │  │                    JVM                          │  │  │
│  │  │  (Java Virtual Machine)                         │  │  │
│  │  │  • Class Loader                                 │  │  │
│  │  │  • Bytecode Verifier                            │  │  │
│  │  │  • Execution Engine                             │  │  │
│  │  └─────────────────────────────────────────────────┘  │  │
│  │  + Java Class Libraries (rt.jar, etc.)                │  │
│  └───────────────────────────────────────────────────────┘  │
│  + Development Tools (javac, java, jar, javadoc, etc.)      │
└─────────────────────────────────────────────────────────────┘
```

#### JVM (Java Virtual Machine)

- **What it is:** An abstract computing machine that enables a computer to run Java programs
- **Purpose:** Executes Java bytecode
- **Key Point:** JVM is platform-dependent (different for Windows, Mac, Linux), but bytecode is platform-independent

**JVM Responsibilities:**

1. Loads bytecode
2. Verifies bytecode
3. Executes bytecode
4. Provides runtime environment

#### JRE (Java Runtime Environment)

- **What it is:** JVM + Core libraries + Other components needed to run Java applications
- **Purpose:** Provides the minimum requirements for executing a Java application
- **Key Point:** If you only want to RUN Java programs, you need JRE

**JRE Contains:**

- JVM
- Core classes (java.lang, java.util, etc.)
- Supporting files

#### JDK (Java Development Kit)

- **What it is:** JRE + Development tools
- **Purpose:** Provides everything needed to develop AND run Java applications
- **Key Point:** If you want to DEVELOP Java programs, you need JDK

**JDK Contains:**

- JRE (which includes JVM)
- Compiler (javac)
- Archiver (jar)
- Documentation generator (javadoc)
- Debugger
- Other development tools

### Platform Independence

Java achieves platform independence through its "Write Once, Run Anywhere" (WORA) principle.

```
┌──────────────────┐
│  Java Source     │
│  (.java file)    │
└────────┬─────────┘
         │ javac (compiler)
         ▼
┌──────────────────┐
│  Bytecode        │
│  (.class file)   │
└────────┬─────────┘
         │
    ┌────┴────┬─────────┬─────────┐
    ▼         ▼         ▼         ▼
┌───────┐ ┌───────┐ ┌───────┐ ┌───────┐
│Windows│ │ Linux │ │ macOS │ │Android│
│  JVM  │ │  JVM  │ │  JVM  │ │  JVM  │
└───────┘ └───────┘ └───────┘ └───────┘
```

**How it Works:**

1. You write Java code in `.java` files
2. The Java compiler (`javac`) compiles it to **bytecode** (`.class` files)
3. Bytecode is platform-independent
4. Each platform has its own JVM implementation
5. The JVM interprets/compiles the bytecode for the specific platform

**Why Bytecode?**

- Bytecode is an intermediate representation
- It's not machine code (platform-specific) nor source code
- JVM can efficiently convert bytecode to native machine code

---

## Intermediate Level

### Java Compilation Process

```
┌─────────────────────────────────────────────────────────────────────────┐
│                        Java Compilation Process                          │
└─────────────────────────────────────────────────────────────────────────┘

Step 1: Source Code
┌──────────────────────────────┐
│  HelloWorld.java             │
│  ─────────────────────────   │
│  public class HelloWorld {   │
│    public static void main.. │
│  }                           │
└──────────────┬───────────────┘
               │
               ▼ javac HelloWorld.java
               
Step 2: Compilation (javac)
┌──────────────────────────────┐
│  • Lexical Analysis          │
│  • Syntax Analysis           │
│  • Semantic Analysis         │
│  • Bytecode Generation       │
└──────────────┬───────────────┘
               │
               ▼
               
Step 3: Bytecode
┌──────────────────────────────┐
│  HelloWorld.class            │
│  ─────────────────────────   │
│  CA FE BA BE (magic number)  │
│  ... bytecode instructions   │
└──────────────┬───────────────┘
               │
               ▼ java HelloWorld
               
Step 4: Execution (JVM)
┌──────────────────────────────┐
│  • Class Loading             │
│  • Bytecode Verification     │
│  • Interpretation/JIT        │
│  • Execution                 │
└──────────────────────────────┘
```

### JVM Architecture

The JVM has three main components:

```
┌─────────────────────────────────────────────────────────────────────────┐
│                           JVM Architecture                              │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                         │
│  ┌────────────────────────────────────────────────────────────────────┐ │
│  │                      CLASS LOADER SUBSYSTEM                        │ │
│  │  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐              │ │
│  │  │   Loading    │→ │   Linking    │→ │Initialization│              │ │
│  │  └──────────────┘  └──────────────┘  └──────────────┘              │ │
│  └────────────────────────────────────────────────────────────────────┘ │
│                                    ↓                                    │
│  ┌────────────────────────────────────────────────────────────────────┐ │
│  │                      RUNTIME DATA AREAS                            │ │
│  │  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐                   │ │
│  │  │Method Area  │ │    Heap     │ │ Java Stacks │ (per thread)      │ │
│  │  │ (shared)    │ │  (shared)   │ │             │                   │ │
│  │  └─────────────┘ └─────────────┘ └─────────────┘                   │ │
│  │  ┌─────────────┐ ┌─────────────┐                                   │ │
│  │  │ PC Register │ │Native Method│ (per thread)                      │ │
│  │  │             │ │   Stacks    │                                   │ │
│  │  └─────────────┘ └─────────────┘                                   │ │
│  └────────────────────────────────────────────────────────────────────┘ │
│                                    ↓                                    │
│  ┌────────────────────────────────────────────────────────────────────┐ │
│  │                       EXECUTION ENGINE                             │ │
│  │  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐              │ │
│  │  │ Interpreter  │  │JIT Compiler  │  │Garbage       │              │ │
│  │  │              │  │              │  │Collector     │              │ │
│  │  └──────────────┘  └──────────────┘  └──────────────┘              │ │
│  └────────────────────────────────────────────────────────────────────┘ │
│                                    ↓                                    │
│  ┌────────────────────────────────────────────────────────────────────┐ │
│  │              JAVA NATIVE INTERFACE (JNI)                           │ │
│  └────────────────────────────────────────────────────────────────────┘ │
│                                    ↓                                    │
│  ┌────────────────────────────────────────────────────────────────────┐ │
│  │              NATIVE METHOD LIBRARIES                               │ │
│  └────────────────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────────────────┘
```

#### Runtime Data Areas


| Area                    | Shared?         | Purpose                                             |
| ----------------------- | --------------- | --------------------------------------------------- |
| **Method Area**         | Yes             | Stores class structures, method data, constant pool |
| **Heap**                | Yes             | Stores all objects and arrays                       |
| **Java Stack**          | No (per thread) | Stores frames, local variables, partial results     |
| **PC Register**         | No (per thread) | Address of current instruction being executed       |
| **Native Method Stack** | No (per thread) | Used for native methods                             |


### Class Loading

Class loading is the process of finding the binary representation of a class and creating a `Class` object from it.

**Three Built-in Class Loaders:**

```
┌─────────────────────────────────────────┐
│         Bootstrap ClassLoader           │  ← Loads core Java classes
│         (Native code, C/C++)            │     (rt.jar, java.lang.*)
└────────────────────┬────────────────────┘
                     │ Parent
                     ▼
┌─────────────────────────────────────────┐
│        Extension ClassLoader            │  ← Loads extension classes
│     (sun.misc.Launcher$ExtClassLoader)  │     (jre/lib/ext)
└────────────────────┬────────────────────┘
                     │ Parent
                     ▼
┌─────────────────────────────────────────┐
│        Application ClassLoader          │  ← Loads application classes
│     (sun.misc.Launcher$AppClassLoader)  │     (classpath)
└─────────────────────────────────────────┘
```

**Delegation Hierarchy (Parent-First):**

1. When a class needs to be loaded, the request goes to the current class loader
2. It delegates to its parent
3. The parent delegates to its parent (and so on)
4. If the parent can't load it, the child tries
5. If no one can load it, `ClassNotFoundException` is thrown

---

## Advanced Level

### JIT Compilation

JIT (Just-In-Time) compilation is a technique to improve the performance of Java applications at runtime.

```
┌─────────────────────────────────────────────────────────────────────────┐
│                      JIT Compilation Process                             │
└─────────────────────────────────────────────────────────────────────────┘

                    ┌─────────────────┐
                    │    Bytecode     │
                    └────────┬────────┘
                             │
              ┌──────────────┴──────────────┐
              ▼                             ▼
     ┌─────────────────┐          ┌─────────────────┐
     │   Interpreter   │          │  JIT Compiler   │
     │ (line by line)  │          │ (hot spots)     │
     └────────┬────────┘          └────────┬────────┘
              │                            │
              │    ┌───────────────────────┘
              ▼    ▼
     ┌─────────────────┐
     │  Native Code    │
     │  (Machine Code) │
     └─────────────────┘
```

**How JIT Works:**

1. Initially, bytecode is interpreted line by line
2. JVM monitors which methods are called frequently ("hot spots")
3. Frequently called methods are compiled to native machine code
4. Next time, native code runs directly (much faster)

**JIT Optimization Techniques:**

- **Inlining** - Replacing method calls with method body
- **Dead code elimination** - Removing unreachable code
- **Loop unrolling** - Reducing loop overhead
- **Escape analysis** - Determining if objects can be stack-allocated

### Bytecode Deep Dive

Bytecode is the instruction set of the JVM. Each instruction is one byte (hence "bytecode").

**Common Bytecode Instructions:**


| Opcode | Mnemonic      | Description                   |
| ------ | ------------- | ----------------------------- |
| 0x00   | nop           | No operation                  |
| 0x01   | aconst_null   | Push null                     |
| 0x03   | iconst_0      | Push int constant 0           |
| 0x10   | bipush        | Push byte                     |
| 0x15   | iload         | Load int from local variable  |
| 0x36   | istore        | Store int into local variable |
| 0x60   | iadd          | Add two ints                  |
| 0xb1   | return        | Return void                   |
| 0xb2   | getstatic     | Get static field              |
| 0xb6   | invokevirtual | Invoke instance method        |


**Viewing Bytecode:**

```bash
javap -c ClassName
```

**Example:**

```java
public class Add {
    public int add(int a, int b) {
        return a + b;
    }
}
```

Bytecode:

```
public int add(int, int);
    Code:
       0: iload_1       // Load a
       1: iload_2       // Load b
       2: iadd          // Add them
       3: ireturn       // Return result
```

### Class Loading Mechanism

**Three Phases of Class Loading:**

```
┌─────────────────────────────────────────────────────────────────────────┐
│                         CLASS LOADING PHASES                             │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  1. LOADING                                                              │
│     ├─ Read .class file from disk/network                               │
│     ├─ Create binary representation                                      │
│     └─ Create java.lang.Class object                                    │
│                                                                          │
│  2. LINKING                                                              │
│     ├─ Verification: Ensure bytecode is valid and safe                  │
│     ├─ Preparation: Allocate memory for static variables                │
│     └─ Resolution: Replace symbolic references with direct references   │
│                                                                          │
│  3. INITIALIZATION                                                       │
│     ├─ Execute static initializers                                      │
│     └─ Initialize static fields                                         │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

**When is a Class Loaded?**

- Creating an instance (`new`)
- Accessing a static field
- Calling a static method
- Reflection (`Class.forName()`)
- Initializing a subclass (parent loaded first)

**Class Loading Example:**

```java
public class ClassLoadingDemo {
    public static void main(String[] args) throws Exception {
        // Get the class loader of this class
        ClassLoader loader = ClassLoadingDemo.class.getClassLoader();
        System.out.println("ClassLoader: " + loader);
        
        // Get parent class loader
        System.out.println("Parent: " + loader.getParent());
        
        // Bootstrap loader returns null
        System.out.println("Bootstrap: " + loader.getParent().getParent());
    }
}
```

---

## Interview Quick Reference

### Key Differences Table


| Aspect    | JVM                               | JRE                      | JDK                   |
| --------- | --------------------------------- | ------------------------ | --------------------- |
| Full Form | Java Virtual Machine              | Java Runtime Environment | Java Development Kit  |
| Purpose   | Execute bytecode                  | Run Java programs        | Develop Java programs |
| Contains  | Execution engine, memory areas    | JVM + Libraries          | JRE + Dev tools       |
| User      | End users don't interact directly | End users                | Developers            |
| Platform  | Platform dependent                | Platform dependent       | Platform dependent    |


### Common Interview Questions

1. **Why is Java platform independent?**
  - Java source code compiles to bytecode, not native machine code
  - Bytecode runs on any platform with a JVM
  - "Write Once, Run Anywhere"
2. **Is JVM platform independent?**
  - No, JVM is platform dependent
  - Different JVM implementations for different OS
  - But JVM ensures bytecode is platform independent
3. **What is bytecode?**
  - Intermediate representation of Java code
  - Platform-independent instruction set for JVM
  - Stored in .class files
4. **What is the role of the ClassLoader?**
  - Loads class files into memory
  - Follows delegation hierarchy
  - Three main loaders: Bootstrap, Extension, Application
5. **What is JIT compilation?**
  - Just-In-Time compilation
  - Compiles frequently used bytecode to native code
  - Improves runtime performance

### Memory Aid

```
JDK = JRE + Development Tools (javac, jar, etc.)
JRE = JVM + Core Libraries
JVM = The actual executor of your code
```

---

## Next Steps

After completing this module:

1. Run the examples in the `examples/` directory
2. Take the quiz in `quiz.md`
3. Complete the exercises in `exercises/`
4. Move to Module 02: Variables and Data Types

