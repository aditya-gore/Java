/**
 * Demonstrates generic classes, generic methods, and bounded type parameters.
 */
import java.util.*;

public class GenericsDemo {

    public static void main(String[] args) {
        System.out.println("=== Generics Demo ===\n");

        // 1. Generic class - Box<T>
        System.out.println("--- 1. Generic Box ---");
        Box<String> stringBox = new Box<>();
        stringBox.set("Hello");
        System.out.println("String box: " + stringBox.get());

        Box<Integer> intBox = new Box<>();
        intBox.set(42);
        System.out.println("Integer box: " + intBox.get());

        // 2. Multiple type parameters - Pair<K,V>
        System.out.println("\n--- 2. Pair<K,V> ---");
        Pair<String, Integer> pair = new Pair<>("Age", 25);
        System.out.println("Pair: " + pair.getKey() + " = " + pair.getValue());

        // 3. Generic method
        System.out.println("\n--- 3. Generic Methods ---");
        Integer[] nums = { 1, 2, 3, 4, 5 };
        String[] words = { "one", "two", "three" };
        printArray(nums);
        printArray(words);
        System.out.println("First of list: " + getFirst(Arrays.asList(10, 20, 30)));

        // 4. Bounded type - NumberBox only accepts Number and subclasses
        System.out.println("\n--- 4. Bounded Type (Number) ---");
        NumberBox<Integer> intNumBox = new NumberBox<>(100);
        NumberBox<Double> doubleNumBox = new NumberBox<>(3.14);
        System.out.println("Integer: " + intNumBox.get());
        System.out.println("Double: " + doubleNumBox.get());
        System.out.println("Sum (as double): " + (intNumBox.get().doubleValue() + doubleNumBox.get().doubleValue()));
    }

    public static <T> void printArray(T[] array) {
        System.out.print("Array: ");
        for (T elem : array) {
            System.out.print(elem + " ");
        }
        System.out.println();
    }

    public static <T> T getFirst(List<T> list) {
        return list.isEmpty() ? null : list.get(0);
    }
}

class Box<T> {
    private T content;

    public void set(T content) {
        this.content = content;
    }

    public T get() {
        return content;
    }
}

class Pair<K, V> {
    private final K key;
    private final V value;

    public Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}

class NumberBox<T extends Number> {
    private final T value;

    public NumberBox(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}
