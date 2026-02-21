/**
 * Exercise 01 Solution: Stream filter/map/collect and Optional.
 */
import java.util.*;
import java.util.stream.*;

public class Exercise01Solution {

    public static void main(String[] args) {
        System.out.println("=== Stream & Optional ===\n");

        List<Integer> numbers = Arrays.asList(3, -1, 4, 15, -2, 8);
        List<Integer> squares = numbers.stream()
                .filter(n -> n > 0)
                .map(n -> n * n)
                .collect(Collectors.toList());
        Optional<Integer> firstGreaterThan10 = numbers.stream()
                .filter(n -> n > 10)
                .findFirst();
        System.out.println("Squares of positives: " + squares);
        System.out.println("First > 10: " + firstGreaterThan10.orElse(null));
    }
}
