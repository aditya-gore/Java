/**
 * Demonstrates try-with-resources with multiple resources and exception suppression.
 */
public class TryWithResourcesDemo {

    public static void main(String[] args) {
        System.out.println("=== Try-with-Resources Demo ===\n");

        // Single resource
        System.out.println("--- Single resource ---");
        try (CounterResource r1 = new CounterResource("R1")) {
            r1.increment();
            r1.increment();
            System.out.println("Count: " + r1.getCount());
        }

        // Multiple resources (closed in reverse order)
        System.out.println("\n--- Multiple resources ---");
        try (CounterResource a = new CounterResource("A");
             CounterResource b = new CounterResource("B");
             CounterResource c = new CounterResource("C")) {
            a.increment();
            b.increment();
            c.increment();
            System.out.println("A=" + a.getCount() + " B=" + b.getCount() + " C=" + c.getCount());
        }
        System.out.println("Resources closed in order: C, B, A");

        // Exception in try - close still runs, then exception propagates
        System.out.println("\n--- Exception in try block ---");
        try (CounterResource r = new CounterResource("R")) {
            r.increment();
            throw new RuntimeException("Something went wrong");
        } catch (RuntimeException e) {
            System.out.println("Caught: " + e.getMessage());
            System.out.println("Suppressed (from close): " + java.util.Arrays.toString(e.getSuppressed()));
        }
    }
}

class CounterResource implements AutoCloseable {
    private final String name;
    private int count;
    private boolean closed;

    public CounterResource(String name) {
        this.name = name;
        this.count = 0;
        this.closed = false;
        System.out.println("  Open " + name);
    }

    public void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }

    @Override
    public void close() {
        if (!closed) {
            closed = true;
            System.out.println("  Close " + name);
        }
    }
}
