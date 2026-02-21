/**
 * Illustrates where primitives, references, and objects live (stack vs heap).
 * Primitives and references: stack (or embedded in object on heap).
 * Objects and arrays: heap.
 */
public class HeapStackDemo {

    public static void main(String[] args) {
        System.out.println("=== Heap vs Stack Demo ===\n");

        // Stack: primitive local variables
        int count = 10;
        double value = 3.14;
        boolean flag = true;
        System.out.println("Primitives (stack): count=" + count + ", value=" + value + ", flag=" + flag);

        // Stack: reference variable; Heap: the actual String object (or pool)
        String message = "Hello";
        System.out.println("Reference (stack) -> Object (heap/pool): " + message);

        // Stack: reference; Heap: the array object and the Integer objects
        Integer[] numbers = new Integer[] { 1, 2, 3 };
        System.out.println("Array reference (stack) -> Array object (heap): " + java.util.Arrays.toString(numbers));

        // Stack: reference; Heap: Person object and its fields
        Person p = new Person("Alice", 30);
        System.out.println("Person reference (stack) -> Person object (heap): " + p);

        // Method call: new stack frame; locals (x, result) on stack
        int result = add(5, 7);
        System.out.println("Method call (new stack frame): add(5,7) = " + result);

        // When method returns, its stack frame is popped; heap objects remain until GC
        System.out.println("\nWhen main() ends, its stack frame is discarded.");
        System.out.println("Heap objects (Person, array) become unreachable and are eligible for GC.");
    }

    static int add(int x, int y) {
        int result = x + y;  // x, y, result on this method's stack frame
        return result;
    }
}

class Person {
    private final String name;
    private final int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}
