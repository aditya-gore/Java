/**
 * Demonstrates wildcards: upper bounded (? extends), lower bounded (? super), and unbounded (?).
 */
import java.util.*;

public class WildcardsDemo {

    public static void main(String[] args) {
        System.out.println("=== Wildcards Demo ===\n");

        // Upper bounded: ? extends Number - read only, accept Number and subclasses
        System.out.println("--- Upper bounded (? extends Number) ---");
        List<Integer> ints = Arrays.asList(1, 2, 3);
        List<Double> doubles = Arrays.asList(1.5, 2.5, 3.5);
        System.out.println("Sum of integers: " + sumOfList(ints));
        System.out.println("Sum of doubles: " + sumOfList(doubles));

        // Lower bounded: ? super Integer - write only, accept Integer and supertypes
        System.out.println("\n--- Lower bounded (? super Integer) ---");
        List<Number> numbers = new ArrayList<>();
        addIntegers(numbers);
        System.out.println("Numbers after addIntegers: " + numbers);

        // Unbounded: ? - when you only use Object methods
        System.out.println("\n--- Unbounded (?) ---");
        List<String> strings = Arrays.asList("a", "b", "c");
        List<Integer> intList = Arrays.asList(1, 2, 3);
        printList(strings);
        printList(intList);
    }

    /** Accepts List of Number or any subtype (Integer, Double, etc.) - read only */
    public static double sumOfList(List<? extends Number> list) {
        double sum = 0;
        for (Number n : list) {
            sum += n.doubleValue();
        }
        return sum;
    }

    /** Accepts List of Integer or any supertype (Number, Object) - can add Integers */
    public static void addIntegers(List<? super Integer> list) {
        list.add(1);
        list.add(2);
        list.add(3);
    }

    /** Accepts any List - only uses Object-level operations */
    public static void printList(List<?> list) {
        System.out.println("List size: " + list.size() + ", elements: " + list);
    }
}
