/**
 * Exercise 01: Stream and Optional
 *
 * TASK: Given a List<Integer>, use the Stream API to:
 * 1. Filter to keep only positive numbers
 * 2. Map each number to its square
 * 3. Collect to a List and print it
 * 4. Find the first element in the original list that is greater than 10,
 *    and print it using Optional (or "Not found" if none).
 *
 * Example: [3, -1, 4, 15, -2, 8] -> squares of positives: [9, 16, 225, 64];
 *          first > 10: 15
 */
import java.util.*;
import java.util.stream.*;

public class Exercise01 {

    public static void main(String[] args) {
        System.out.println("=== Stream & Optional ===\n");

        List<Integer> numbers = Arrays.asList(3, -1, 4, 15, -2, 8);
        // TODO: List<Integer> squares = ...
        // TODO: Optional<Integer> firstGreaterThan10 = ...
        // System.out.println("Squares of positives: " + squares);
        // System.out.println("First > 10: " + firstGreaterThan10.orElse(null));
    }
}
