# Module 08: Exception Handling

## Table of Contents
- [Exception Hierarchy](#exception-hierarchy)
- [Checked vs Unchecked Exceptions](#checked-vs-unchecked-exceptions)
- [Try-Catch-Finally](#try-catch-finally)
- [Try-with-Resources](#try-with-resources)
- [Throwing Exceptions](#throwing-exceptions)
- [Custom Exceptions](#custom-exceptions)
- [Best Practices](#best-practices)
- [Interview Quick Reference](#interview-quick-reference)

---

## Exception Hierarchy

```
                        java.lang.Throwable
                               │
              ┌────────────────┴────────────────┐
              │                                 │
        java.lang.Error                java.lang.Exception
        (Unrecoverable)                 (Recoverable)
              │                                 │
    ┌─────────┼─────────┐          ┌───────────┼───────────┐
    │         │         │          │           │           │
OutOfMemory StackOverflow     IOException  SQLException  RuntimeException
Error       Error              (Checked)   (Checked)     (Unchecked)
                                                              │
                                              ┌───────────────┼───────────────┐
                                              │               │               │
                                    NullPointer    ArrayIndexOutOf  IllegalArgument
                                    Exception      BoundsException  Exception
```

---

## Checked vs Unchecked Exceptions

### Checked Exceptions
- Checked at compile time
- Must be handled (try-catch) or declared (throws)
- Extend `Exception` (but not `RuntimeException`)
- Examples: `IOException`, `SQLException`, `ClassNotFoundException`

### Unchecked Exceptions
- Not checked at compile time
- Don't need to be declared
- Extend `RuntimeException`
- Examples: `NullPointerException`, `ArrayIndexOutOfBoundsException`

```java
// Checked - must handle or declare
public void readFile() throws IOException {
    FileReader reader = new FileReader("file.txt");
}

// Unchecked - optional handling
public void divide(int a, int b) {
    int result = a / b;  // May throw ArithmeticException
}
```

---

## Try-Catch-Finally

```java
try {
    // Code that may throw exception
    int result = 10 / 0;
} catch (ArithmeticException e) {
    // Handle specific exception
    System.out.println("Cannot divide by zero: " + e.getMessage());
} catch (Exception e) {
    // Handle any other exception
    System.out.println("Error: " + e.getMessage());
} finally {
    // Always executes (cleanup code)
    System.out.println("Finally block executed");
}
```

### Multi-catch (Java 7+)

```java
try {
    // code
} catch (IOException | SQLException e) {
    // Handle both with same code
    System.out.println("IO or SQL error: " + e.getMessage());
}
```

### Finally Block Rules
- Always executes (even after return)
- Used for cleanup (closing resources)
- Don't use return in finally (overrides try/catch return)

---

## Try-with-Resources (Java 7+)

Automatically closes resources implementing `AutoCloseable`.

```java
// Old way
BufferedReader reader = null;
try {
    reader = new BufferedReader(new FileReader("file.txt"));
    String line = reader.readLine();
} finally {
    if (reader != null) {
        reader.close();
    }
}

// Try-with-resources (modern)
try (BufferedReader reader = new BufferedReader(new FileReader("file.txt"))) {
    String line = reader.readLine();
}  // Automatically closed

// Multiple resources
try (FileInputStream fis = new FileInputStream("input.txt");
     FileOutputStream fos = new FileOutputStream("output.txt")) {
    // Use both streams
}  // Both automatically closed in reverse order
```

---

## Throwing Exceptions

### throw Keyword
```java
public void setAge(int age) {
    if (age < 0) {
        throw new IllegalArgumentException("Age cannot be negative");
    }
    this.age = age;
}
```

### throws Keyword
```java
public void readFile(String path) throws IOException {
    // Declares that this method may throw IOException
    FileReader reader = new FileReader(path);
}
```

### Rethrowing Exceptions
```java
public void process() throws IOException {
    try {
        readFile("data.txt");
    } catch (IOException e) {
        System.out.println("Logging error: " + e.getMessage());
        throw e;  // Rethrow after logging
    }
}
```

---

## Custom Exceptions

### Checked Custom Exception
```java
public class InsufficientFundsException extends Exception {
    private double amount;
    
    public InsufficientFundsException(double amount) {
        super("Insufficient funds. Shortage: " + amount);
        this.amount = amount;
    }
    
    public double getAmount() {
        return amount;
    }
}
```

### Unchecked Custom Exception
```java
public class InvalidUserException extends RuntimeException {
    public InvalidUserException(String message) {
        super(message);
    }
    
    public InvalidUserException(String message, Throwable cause) {
        super(message, cause);
    }
}
```

### Usage
```java
public void withdraw(double amount) throws InsufficientFundsException {
    if (amount > balance) {
        throw new InsufficientFundsException(amount - balance);
    }
    balance -= amount;
}
```

---

## Best Practices

```
┌─────────────────────────────────────────────────────────────────────────┐
│                    Exception Handling Best Practices                     │
├─────────────────────────────────────────────────────────────────────────┤
│                                                                          │
│  DO:                                                                     │
│  ✓ Catch specific exceptions, not generic Exception                     │
│  ✓ Use try-with-resources for AutoCloseable resources                   │
│  ✓ Log exceptions with full stack trace                                 │
│  ✓ Throw early, catch late                                              │
│  ✓ Include meaningful messages in exceptions                            │
│  ✓ Use custom exceptions for domain-specific errors                     │
│                                                                          │
│  DON'T:                                                                  │
│  ✗ Catch Exception or Throwable blindly                                 │
│  ✗ Swallow exceptions (empty catch block)                               │
│  ✗ Use exceptions for flow control                                      │
│  ✗ Log and rethrow the same exception                                   │
│  ✗ Return null instead of throwing exception                            │
│  ✗ Put return in finally block                                          │
│                                                                          │
└─────────────────────────────────────────────────────────────────────────┘
```

---

## Interview Quick Reference

### Common Questions

**Q1: Difference between throw and throws?**
- `throw`: Actually throws an exception
- `throws`: Declares that method may throw exception

**Q2: Can finally block be skipped?**
Yes, only when:
- `System.exit()` is called
- JVM crashes
- Infinite loop in try/catch

**Q3: What is exception chaining?**
```java
try {
    // code
} catch (SQLException e) {
    throw new DataAccessException("DB error", e);  // Chain the cause
}
```

**Q4: Error vs Exception?**
- Error: Unrecoverable (OutOfMemoryError, StackOverflowError)
- Exception: Recoverable, should be handled

**Q5: What is suppressed exception?**
In try-with-resources, if close() throws exception while another exception is being thrown, the close exception is "suppressed".

```java
Throwable[] suppressed = exception.getSuppressed();
```

### Quick Reference

| Exception Type | Checked? | Must Handle? | Example |
|---------------|----------|--------------|---------|
| Error | No | No | OutOfMemoryError |
| RuntimeException | No | No | NullPointerException |
| Exception (other) | Yes | Yes | IOException |

---

## Next Steps

1. Run the examples in `examples/`
2. Take the quiz in `quiz.md`
3. Complete the exercises
4. Move to Module 09: Collections Framework
