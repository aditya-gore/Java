/**
 * Demonstrates Optional: creation, safe access, and avoiding NPE.
 */
import java.util.*;

public class OptionalDemo {

    public static void main(String[] args) {
        System.out.println("=== Optional Demo ===\n");

        // Creating Optional
        System.out.println("--- Creating Optional ---");
        Optional<String> present = Optional.of("Hello");
        Optional<String> empty = Optional.empty();
        Optional<String> nullable = Optional.ofNullable(null);
        System.out.println("  of(\"Hello\"): " + present);
        System.out.println("  empty(): " + empty);
        System.out.println("  ofNullable(null): " + nullable);

        // Checking and getting
        System.out.println("\n--- Checking and Getting ---");
        System.out.println("  present.isPresent(): " + present.isPresent());
        System.out.println("  empty.isPresent(): " + empty.isPresent());
        present.ifPresent(s -> System.out.println("  ifPresent: " + s));
        System.out.println("  present.orElse(\"default\"): " + present.orElse("default"));
        System.out.println("  empty.orElse(\"default\"): " + empty.orElse("default"));

        // orElseGet (lazy)
        System.out.println("\n--- orElseGet (lazy) ---");
        String value = empty.orElseGet(() -> "Computed default");
        System.out.println("  empty.orElseGet(...): " + value);

        // map and flatMap
        System.out.println("\n--- map and flatMap ---");
        Optional<Integer> length = present.map(String::length);
        System.out.println("  present.map(String::length): " + length);
        Optional<String> upper = present.map(String::toUpperCase);
        System.out.println("  present.map(toUpperCase): " + upper);

        // Chaining - avoid NPE when finding user name
        System.out.println("\n--- Chaining (avoid NPE) ---");
        Optional<User> user = Optional.of(new User("Alice"));
        String name = user.map(User::getName).orElse("Unknown");
        System.out.println("  User name: " + name);
        Optional<User> noUser = Optional.empty();
        String name2 = noUser.map(User::getName).orElse("Unknown");
        System.out.println("  No user name: " + name2);
    }

    static class User {
        private final String name;
        User(String name) { this.name = name; }
        String getName() { return name; }
    }
}
