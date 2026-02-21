# Core Java Interview Questions

## JVM, JRE, JDK

### Q1: What is the difference between JDK, JRE, and JVM?
**Answer:**
- **JVM (Java Virtual Machine)**: Executes Java bytecode. Platform-dependent.
- **JRE (Java Runtime Environment)**: JVM + core libraries. Needed to run Java programs.
- **JDK (Java Development Kit)**: JRE + development tools (javac, jar, etc.). Needed to develop Java programs.

### Q2: Is Java platform independent?
**Answer:** Java bytecode is platform independent, but the JVM is platform dependent. Different JVM implementations exist for different operating systems.

### Q3: What is bytecode?
**Answer:** Bytecode is the intermediate representation of Java code. The `.java` file is compiled to `.class` file containing bytecode. JVM executes this bytecode.

---

## Variables and Data Types

### Q4: What is the difference between == and equals()?
**Answer:**
- `==` compares references (memory addresses) for objects, values for primitives
- `equals()` compares content (if properly overridden)

```java
String s1 = new String("Hello");
String s2 = new String("Hello");
s1 == s2;       // false (different objects)
s1.equals(s2);  // true (same content)
```

### Q5: Why is String immutable in Java?
**Answer:**
1. **Security**: Strings are used in class loading, network connections, file paths
2. **Thread safety**: Immutable objects are inherently thread-safe
3. **Caching**: String pool optimization relies on immutability
4. **Hashcode caching**: Hash can be computed once and cached

### Q6: What is the String pool?
**Answer:** A special memory region in the heap that stores string literals. When you create a string literal, JVM checks if it exists in the pool. If yes, returns existing reference; if no, creates new string in pool.

### Q7: What's the difference between String, StringBuilder, and StringBuffer?
**Answer:**
| Feature | String | StringBuilder | StringBuffer |
|---------|--------|---------------|--------------|
| Mutable | No | Yes | Yes |
| Thread-safe | Yes (immutable) | No | Yes |
| Performance | Slow for concat | Fast | Slower than SB |

---

## OOP Concepts

### Q8: What are the four pillars of OOP?
**Answer:**
1. **Encapsulation**: Hiding internal state, exposing via methods
2. **Inheritance**: Acquiring properties from parent class
3. **Polymorphism**: Same interface, different implementations
4. **Abstraction**: Hiding complexity, showing essential features

### Q9: What is the difference between method overloading and overriding?
**Answer:**
| Overloading | Overriding |
|-------------|------------|
| Same class | Parent-child |
| Different parameters | Same signature |
| Compile-time | Runtime |
| Return type can differ | Must be same/covariant |

### Q10: Can we override static methods?
**Answer:** No. Static methods belong to the class, not instances. They can be "hidden" (redefined in subclass) but not overridden. The method called depends on reference type, not object type.

### Q11: What is the diamond problem?
**Answer:** Ambiguity when a class inherits from two classes with the same method. Java avoids this by not allowing multiple class inheritance. With interfaces, if two interfaces have the same default method, the implementing class must explicitly override it.

---

## Exception Handling

### Q12: What is the difference between checked and unchecked exceptions?
**Answer:**
- **Checked**: Must be handled or declared. Extend `Exception` (not `RuntimeException`). Example: `IOException`
- **Unchecked**: Optional handling. Extend `RuntimeException`. Example: `NullPointerException`

### Q13: What is the difference between throw and throws?
**Answer:**
- `throw`: Actually throws an exception
- `throws`: Declares that method may throw an exception

### Q14: Can finally block be skipped?
**Answer:** Yes, only when:
- `System.exit()` is called
- JVM crashes
- Infinite loop in try/catch
- Thread is killed

### Q15: What is try-with-resources?
**Answer:** Automatic resource management (Java 7+). Resources implementing `AutoCloseable` are automatically closed after the try block.

```java
try (BufferedReader br = new BufferedReader(new FileReader("file.txt"))) {
    // use br
}  // automatically closed
```

---

## Collections

### Q16: What is the difference between ArrayList and LinkedList?
**Answer:**
| Operation | ArrayList | LinkedList |
|-----------|-----------|------------|
| get(index) | O(1) | O(n) |
| add(element) | O(1) amortized | O(1) |
| add(index) | O(n) | O(n) |
| remove(index) | O(n) | O(n) |

Use ArrayList for random access, LinkedList for frequent insert/delete at ends.

### Q17: How does HashMap work internally?
**Answer:**
1. Uses array of buckets
2. Key's `hashCode()` determines bucket index
3. Multiple keys in same bucket form linked list (or tree in Java 8+)
4. On `get()`, uses `hashCode()` to find bucket, then `equals()` to find exact key

### Q18: Why do we need to override both equals() and hashCode()?
**Answer:** HashMap uses `hashCode()` to find the bucket and `equals()` to find the exact key within the bucket. If only `equals()` is overridden, logically equal objects may end up in different buckets.

### Q19: What is the difference between HashMap and Hashtable?
**Answer:**
| HashMap | Hashtable |
|---------|-----------|
| Not synchronized | Synchronized |
| Allows null key/values | No nulls |
| Faster | Slower |
| Not legacy | Legacy class |

### Q20: What is the difference between fail-fast and fail-safe iterators?
**Answer:**
- **Fail-fast**: Throws `ConcurrentModificationException` if collection is modified during iteration. (ArrayList, HashMap)
- **Fail-safe**: Works on a copy, no exception. (CopyOnWriteArrayList, ConcurrentHashMap)

---

## Generics

### Q21: What is type erasure?
**Answer:** Generic type information is removed at compile time. `List<String>` becomes `List<Object>` at runtime. This is why you can't do `if (obj instanceof List<String>)`.

### Q22: What is the difference between `<?>` and `<Object>`?
**Answer:**
- `List<?>`: Can accept any type, but can only read (as Object)
- `List<Object>`: Can only accept exactly `List<Object>`

### Q23: What is PECS?
**Answer:** Producer Extends, Consumer Super
- `<? extends T>`: Use when only reading (producing) from collection
- `<? super T>`: Use when only writing (consuming) to collection

---

## Memory Management

### Q24: What is the difference between Stack and Heap memory?
**Answer:**
| Stack | Heap |
|-------|------|
| Method calls, local variables | Objects |
| LIFO, fast access | Slower access |
| Thread-private | Shared |
| Auto deallocated | Garbage collected |
| StackOverflowError | OutOfMemoryError |

### Q25: What are the different generations in heap?
**Answer:**
- **Young Generation**: New objects (Eden + Survivor spaces)
- **Old Generation**: Long-lived objects

Minor GC: Young generation
Major GC: Old generation

### Q26: Can we force garbage collection?
**Answer:** No. `System.gc()` is only a suggestion to JVM. The JVM decides when to actually run GC.

---

## Functional Programming

### Q27: What is a functional interface?
**Answer:** An interface with exactly one abstract method. Can be used with lambda expressions. Annotated with `@FunctionalInterface`.

### Q28: What is the difference between intermediate and terminal operations in streams?
**Answer:**
- **Intermediate**: Return stream, lazy (filter, map, sorted)
- **Terminal**: Produce result, trigger execution (collect, forEach, count)

### Q29: What is Optional?
**Answer:** A container that may or may not contain a non-null value. Helps avoid `NullPointerException`.

```java
Optional<String> opt = Optional.ofNullable(possiblyNull);
String result = opt.orElse("default");
```

---

## Miscellaneous

### Q30: What is the difference between final, finally, and finalize?
**Answer:**
- `final`: Keyword for constants, preventing inheritance/overriding
- `finally`: Block that always executes after try/catch
- `finalize()`: Deprecated method called before GC (don't use)

### Q31: What is the difference between abstract class and interface?
**Answer:**
| Abstract Class | Interface |
|----------------|-----------|
| Single inheritance | Multiple implementation |
| Has constructor | No constructor |
| Instance variables | Only constants |
| Any access modifier | public by default |

### Q32: What are marker interfaces?
**Answer:** Interfaces with no methods that "mark" a class as having a certain property. Examples: `Serializable`, `Cloneable`. Modern alternative: annotations.

### Q33: How to create an immutable class?
**Answer:**
1. Make class `final`
2. Make all fields `private final`
3. No setters
4. Deep copy mutable objects in constructor
5. Return copies of mutable objects in getters

### Q34: What are the different ways to create a Singleton?
**Answer:**
1. Eager initialization
2. Lazy initialization
3. Double-checked locking
4. Bill Pugh (inner class)
5. Enum (recommended)

### Q35: What design patterns have you used?
**Answer:** Common ones to mention:
- **Singleton**: Configuration, Logger
- **Factory**: Object creation
- **Builder**: Complex object construction
- **Strategy**: Interchangeable algorithms
- **Observer**: Event handling
- **Decorator**: Adding behavior dynamically
