# Module 11: Memory Management and Garbage Collection

## Table of Contents
- [JVM Memory Areas](#jvm-memory-areas)
- [Heap vs Stack](#heap-vs-stack)
- [Garbage Collection Basics](#garbage-collection-basics)
- [GC Algorithms](#gc-algorithms)
- [Memory Leaks](#memory-leaks)
- [Interview Quick Reference](#interview-quick-reference)

---

## JVM Memory Areas

```
┌─────────────────────────────────────────────────────────────────────────┐
│                         JVM Memory Structure                             │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  ┌─────────────────────────────────────────────────────────────────┐    │
│  │                    HEAP (Shared among threads)                   │    │
│  │  ┌───────────────────────────────────────────────────────────┐  │    │
│  │  │                    Young Generation                        │  │    │
│  │  │  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐        │  │    │
│  │  │  │    Eden     │  │  Survivor   │  │  Survivor   │        │  │    │
│  │  │  │             │  │     S0      │  │     S1      │        │  │    │
│  │  │  └─────────────┘  └─────────────┘  └─────────────┘        │  │    │
│  │  └───────────────────────────────────────────────────────────┘  │    │
│  │  ┌───────────────────────────────────────────────────────────┐  │    │
│  │  │                    Old Generation                          │  │    │
│  │  │                    (Tenured Space)                         │  │    │
│  │  └───────────────────────────────────────────────────────────┘  │    │
│  └─────────────────────────────────────────────────────────────────┘    │
│                                                                          │
│  ┌──────────────────────┐  ┌──────────────────────┐                     │
│  │     Method Area      │  │       Stack          │  (Per Thread)       │
│  │  (Metaspace Java8+)  │  │  ┌────────────────┐  │                     │
│  │  • Class metadata    │  │  │ Stack Frame 3  │  │                     │
│  │  • Constants         │  │  ├────────────────┤  │                     │
│  │  • Static variables  │  │  │ Stack Frame 2  │  │                     │
│  └──────────────────────┘  │  ├────────────────┤  │                     │
│                            │  │ Stack Frame 1  │  │                     │
│  ┌──────────────────────┐  │  └────────────────┘  │                     │
│  │    PC Register       │  └──────────────────────┘                     │
│  │   (Per Thread)       │                                               │
│  └──────────────────────┘                                               │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

---

## Heap vs Stack

| Feature | Stack | Heap |
|---------|-------|------|
| Storage | Local variables, method calls | Objects, instance variables |
| Lifetime | Method scope | Until garbage collected |
| Access | Fast (LIFO) | Slower |
| Size | Limited | Larger |
| Thread Safety | Thread-private | Shared (needs sync) |
| Error | StackOverflowError | OutOfMemoryError |

```java
public void example() {
    int x = 10;                    // Stack (primitive)
    String s = "Hello";            // Reference on Stack, String in Pool
    Person p = new Person();       // Reference on Stack, Object on Heap
    int[] arr = new int[5];        // Reference on Stack, Array on Heap
}
```

---

## Garbage Collection Basics

### What is GC?
Automatic memory management that:
1. Identifies unreachable objects
2. Reclaims their memory
3. Compacts heap (optionally)

### Object Lifecycle
```
┌─────────────┐    ┌─────────────┐    ┌─────────────┐
│   Created   │───→│  Reachable  │───→│Unreachable  │
│  (new)      │    │ (in use)    │    │ (eligible)  │
└─────────────┘    └─────────────┘    └──────┬──────┘
                                             │
                                             ▼
                                    ┌─────────────┐
                                    │  Collected  │
                                    │  (memory    │
                                    │   freed)    │
                                    └─────────────┘
```

### Generational GC
- **Young Generation**: New objects, frequent GC (Minor GC)
  - Eden: Initial allocation
  - Survivor spaces (S0, S1): Survived objects
- **Old Generation**: Long-lived objects, infrequent GC (Major GC)

```
Object Creation Flow:
1. Object created in Eden
2. Minor GC: Surviving objects → S0
3. Next Minor GC: Survivors from Eden + S0 → S1
4. After N cycles: Promoted to Old Generation
```

---

## GC Algorithms

### Serial GC
- Single-threaded
- Stop-the-world
- Best for: Small apps, single CPU
- `-XX:+UseSerialGC`

### Parallel GC
- Multi-threaded
- Throughput-focused
- Best for: Batch processing
- `-XX:+UseParallelGC`

### G1 GC (Garbage First)
- Default since Java 9
- Low pause times
- Region-based heap
- `-XX:+UseG1GC`

### ZGC (Java 11+)
- Ultra-low latency (<10ms pauses)
- Scalable (terabytes of heap)
- `-XX:+UseZGC`

---

## Memory Leaks

Common causes:
1. **Unclosed resources**
2. **Static collections**
3. **Inner class references**
4. **Listeners not removed**
5. **Thread locals not cleared**

```java
// Memory leak example
public class LeakyClass {
    private static List<Object> cache = new ArrayList<>();
    
    public void addToCache(Object obj) {
        cache.add(obj);  // Never removed, grows forever
    }
}

// Prevention
public class SafeClass {
    private Map<String, WeakReference<Object>> cache = new HashMap<>();
    
    public void addToCache(String key, Object obj) {
        cache.put(key, new WeakReference<>(obj));  // Can be GC'd
    }
}
```

---

## Interview Quick Reference

### Common Questions

**Q1: How does GC identify garbage?**
- Mark and Sweep: Mark reachable objects, sweep unmarked
- Reference counting (not used by JVM): Count references to object

**Q2: Can we force GC?**
No. `System.gc()` is just a suggestion to JVM.

**Q3: What is finalize()?**
Deprecated method called before GC. Use try-with-resources instead.

**Q4: What are GC roots?**
- Local variables
- Active threads
- Static variables
- JNI references

**Q5: Young vs Old Generation?**
- Young: New objects, frequent GC
- Old: Long-lived, infrequent GC

### JVM Flags

```bash
# Set heap size
-Xms512m          # Initial heap
-Xmx2g            # Maximum heap

# GC selection
-XX:+UseG1GC      # Use G1 (default Java 9+)
-XX:+UseZGC       # Use ZGC (Java 11+)

# GC logging
-verbose:gc
-Xlog:gc*
```

---

## Next Steps

1. Run memory analysis examples
2. Take the quiz
3. Move to Module 12: Functional Programming
