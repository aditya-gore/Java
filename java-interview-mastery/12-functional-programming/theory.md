# Module 12: Functional Programming (Lambda & Streams)

## Table of Contents
- [Lambda Expressions](#lambda-expressions)
- [Method References](#method-references)
- [Functional Interfaces](#functional-interfaces)
- [Stream API](#stream-api)
- [Optional Class](#optional-class)
- [Interview Quick Reference](#interview-quick-reference)

---

## Lambda Expressions

Lambda expressions provide a concise way to represent functional interfaces.

### Syntax
```java
// Full syntax
(parameters) -> { statements; return value; }

// Simplified forms
(a, b) -> a + b                    // Multiple params, single expression
a -> a * 2                         // Single param, single expression
() -> System.out.println("Hello")  // No params
```

### Examples
```java
// Before lambda
Runnable r1 = new Runnable() {
    @Override
    public void run() {
        System.out.println("Running");
    }
};

// With lambda
Runnable r2 = () -> System.out.println("Running");

// Comparator
Comparator<String> comp = (s1, s2) -> s1.length() - s2.length();
```

---

## Method References

Shorthand for lambdas that just call a method.

| Type | Syntax | Lambda Equivalent |
|------|--------|-------------------|
| Static method | `ClassName::staticMethod` | `x -> ClassName.staticMethod(x)` |
| Instance method | `object::instanceMethod` | `x -> object.instanceMethod(x)` |
| Instance method on param | `ClassName::instanceMethod` | `x -> x.instanceMethod()` |
| Constructor | `ClassName::new` | `x -> new ClassName(x)` |

```java
// Static method reference
Function<String, Integer> parseInt = Integer::parseInt;

// Instance method reference
String str = "HELLO";
Supplier<String> toLowerCase = str::toLowerCase;

// Instance method on parameter
Function<String, String> toUpper = String::toUpperCase;

// Constructor reference
Supplier<ArrayList<String>> newList = ArrayList::new;
```

---

## Functional Interfaces

### Built-in Functional Interfaces

```java
// Function<T, R> - takes T, returns R
Function<String, Integer> length = s -> s.length();
length.apply("Hello");  // 5

// Predicate<T> - takes T, returns boolean
Predicate<Integer> isEven = n -> n % 2 == 0;
isEven.test(4);  // true

// Consumer<T> - takes T, returns nothing
Consumer<String> printer = s -> System.out.println(s);
printer.accept("Hello");

// Supplier<T> - takes nothing, returns T
Supplier<Double> random = () -> Math.random();
random.get();

// BiFunction<T, U, R> - takes T and U, returns R
BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
add.apply(5, 3);  // 8

// UnaryOperator<T> - takes T, returns T
UnaryOperator<Integer> square = n -> n * n;

// BinaryOperator<T> - takes two T, returns T
BinaryOperator<Integer> max = (a, b) -> a > b ? a : b;
```

---

## Stream API

Streams provide functional operations on collections.

### Creating Streams
```java
// From collection
List<String> list = Arrays.asList("a", "b", "c");
Stream<String> stream1 = list.stream();

// From array
String[] arr = {"a", "b", "c"};
Stream<String> stream2 = Arrays.stream(arr);

// Static methods
Stream<String> stream3 = Stream.of("a", "b", "c");
Stream<Integer> stream4 = Stream.iterate(0, n -> n + 1).limit(10);
```

### Intermediate Operations (Lazy)
```java
List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David");

names.stream()
    .filter(n -> n.length() > 4)      // Filter
    .map(String::toUpperCase)          // Transform
    .sorted()                          // Sort
    .distinct()                        // Remove duplicates
    .limit(3)                          // Limit results
    .skip(1)                           // Skip first n
    .peek(System.out::println);        // Debug
```

### Terminal Operations (Trigger execution)
```java
// Collect to list
List<String> result = names.stream()
    .filter(n -> n.startsWith("A"))
    .collect(Collectors.toList());

// Count
long count = names.stream().count();

// Find
Optional<String> first = names.stream().findFirst();
Optional<String> any = names.stream().findAny();

// Match
boolean allMatch = names.stream().allMatch(n -> n.length() > 2);
boolean anyMatch = names.stream().anyMatch(n -> n.startsWith("A"));
boolean noneMatch = names.stream().noneMatch(n -> n.isEmpty());

// Reduce
int sum = IntStream.range(1, 6).reduce(0, Integer::sum);

// forEach
names.stream().forEach(System.out::println);
```

### Collectors
```java
// To different collections
List<String> toList = stream.collect(Collectors.toList());
Set<String> toSet = stream.collect(Collectors.toSet());
Map<String, Integer> toMap = stream.collect(
    Collectors.toMap(Function.identity(), String::length));

// Joining
String joined = names.stream().collect(Collectors.joining(", "));

// Grouping
Map<Integer, List<String>> byLength = names.stream()
    .collect(Collectors.groupingBy(String::length));

// Partitioning
Map<Boolean, List<String>> partitioned = names.stream()
    .collect(Collectors.partitioningBy(n -> n.length() > 4));

// Statistics
IntSummaryStatistics stats = names.stream()
    .collect(Collectors.summarizingInt(String::length));
```

---

## Optional Class

Avoids NullPointerException.

```java
// Creating Optional
Optional<String> empty = Optional.empty();
Optional<String> present = Optional.of("Hello");
Optional<String> nullable = Optional.ofNullable(possiblyNull);

// Checking and getting
if (optional.isPresent()) {
    String value = optional.get();
}

// Better alternatives
optional.ifPresent(System.out::println);
String value = optional.orElse("default");
String value2 = optional.orElseGet(() -> computeDefault());
String value3 = optional.orElseThrow(() -> new RuntimeException("Not found"));

// Chaining
Optional<String> result = optional
    .filter(s -> s.length() > 3)
    .map(String::toUpperCase)
    .flatMap(s -> Optional.of(s + "!"));
```

---

## Interview Quick Reference

### Common Questions

**Q1: Stream vs Collection?**
- Collection: In-memory data structure
- Stream: Lazy computation, doesn't store data

**Q2: Intermediate vs Terminal operations?**
- Intermediate: Return stream, lazy (filter, map)
- Terminal: Produce result, trigger execution (collect, forEach)

**Q3: What is lazy evaluation?**
Stream operations are only executed when terminal operation is called.

**Q4: Parallel streams?**
```java
list.parallelStream().forEach(System.out::println);
```
Uses ForkJoinPool, good for CPU-intensive tasks.

**Q5: Can we reuse a stream?**
No. Streams can only be consumed once.

### Stream Pipeline Pattern
```java
collection.stream()
    .filter(...)    // What to include
    .map(...)       // How to transform
    .sorted(...)    // How to order
    .collect(...);  // How to gather results
```

---

## Next Steps

1. Practice stream operations
2. Take the quiz
3. Move to Module 13: Reflection and Annotations
