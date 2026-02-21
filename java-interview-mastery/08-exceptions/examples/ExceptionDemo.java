/**
 * Demonstrates exception handling: checked vs unchecked, try-catch-finally,
 * custom exceptions, and throwing.
 */
public class ExceptionDemo {

    public static void main(String[] args) {
        System.out.println("=== Exception Handling Demo ===\n");

        // 1. Unchecked exception (no throws required)
        System.out.println("--- 1. Unchecked Exception ---");
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // 2. Multiple catch, finally
        System.out.println("\n--- 2. Try-Catch-Finally ---");
        try {
            int[] arr = { 1, 2, 3 };
            System.out.println(arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Other error: " + e.getMessage());
        } finally {
            System.out.println("Finally block always runs (cleanup)");
        }

        // 3. throw - unchecked
        System.out.println("\n--- 3. Throwing Exceptions ---");
        try {
            setAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // 4. Custom exception (checked)
        System.out.println("\n--- 4. Custom Checked Exception ---");
        try {
            withdraw(100, 50);
            withdraw(100, 150);
        } catch (InsufficientFundsException e) {
            System.out.println("Caught: " + e.getMessage());
            System.out.println("Shortage: " + e.getShortage());
        }

        // 5. Try-with-resources (AutoCloseable)
        System.out.println("\n--- 5. Try-with-Resources ---");
        try (SimpleResource resource = new SimpleResource("DemoResource")) {
            resource.use();
        }
        System.out.println("Resource closed automatically");
    }

    static void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative: " + age);
        }
        System.out.println("Age set to " + age);
    }

    static void withdraw(double balance, double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(amount - balance);
        }
        System.out.println("Withdrew " + amount + ", remaining: " + (balance - amount));
    }
}

/** Custom checked exception */
class InsufficientFundsException extends Exception {
    private final double shortage;

    public InsufficientFundsException(double shortage) {
        super("Insufficient funds. Shortage: " + shortage);
        this.shortage = shortage;
    }

    public double getShortage() {
        return shortage;
    }
}

/** Simple AutoCloseable for try-with-resources demo */
class SimpleResource implements AutoCloseable {
    private final String name;
    private boolean closed;

    public SimpleResource(String name) {
        this.name = name;
        this.closed = false;
        System.out.println("Opened: " + name);
    }

    public void use() {
        if (closed) throw new IllegalStateException("Resource already closed");
        System.out.println("Using: " + name);
    }

    @Override
    public void close() {
        if (!closed) {
            closed = true;
            System.out.println("Closed: " + name);
        }
    }
}
