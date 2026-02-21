/**
 * Demonstrates lambda expressions, functional interfaces, and Stream API.
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class LambdaStreamDemo {

    public static void main(String[] args) {
        System.out.println("=== Lambda & Stream Demo ===\n");

        // 1. Lambda expressions
        System.out.println("--- 1. Lambdas ---");
        Runnable r = () -> System.out.println("  Running!");
        r.run();
        Function<String, Integer> length = s -> s.length();
        System.out.println("  \"Hello\" length: " + length.apply("Hello"));
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("  isEven(4): " + isEven.test(4));

        // 2. Method references
        System.out.println("\n--- 2. Method References ---");
        Function<String, String> upper = String::toUpperCase;
        System.out.println("  toUpperCase: " + upper.apply("hello"));
        Consumer<String> printer = System.out::println;
        printer.accept("  Printed via method reference");

        // 3. Stream - filter, map, collect
        System.out.println("\n--- 3. Stream (filter, map, collect) ---");
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve");
        List<String> longNames = names.stream()
                .filter(n -> n.length() > 4)
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.println("  Names with length > 4 (uppercase): " + longNames);

        // 4. Stream - reduce, count
        System.out.println("\n--- 4. Stream (reduce, count) ---");
        int sum = IntStream.range(1, 6).reduce(0, Integer::sum);
        System.out.println("  Sum 1..5: " + sum);
        long count = names.stream().filter(n -> n.startsWith("A") || n.startsWith("B")).count();
        System.out.println("  Count names starting with A or B: " + count);

        // 5. Optional
        System.out.println("\n--- 5. Optional ---");
        Optional<String> first = names.stream().filter(n -> n.length() == 5).findFirst();
        System.out.println("  First name with length 5: " + first.orElse("(none)"));
        first.ifPresent(s -> System.out.println("  ifPresent: " + s));
    }
}
