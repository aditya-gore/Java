/**
 * Exercise 01: Heap vs Stack Awareness
 *
 * TASK: Write a small program that illustrates:
 * 1. A method that creates a large object (e.g. a large array or a simple
 *    wrapper class holding a large array) and returns it. The reference is
 *    in a local variable in main - the object lives on the heap.
 * 2. A method that only uses primitives and returns a primitive - no heap
 *    allocation for the return value.
 *
 * Print a message in main indicating which variables are references (stack)
 * pointing to heap objects, and which are primitives (stack only).
 */
public class Exercise01 {

    public static void main(String[] args) {
        System.out.println("=== Heap vs Stack ===\n");

        // TODO: int primitive = getPrimitive();
        // TODO: BigObject ref = createBigObject();
        // TODO: Print which is stack-only and which is reference to heap
    }

    // TODO: static int getPrimitive() { return 42; }
    // TODO: static BigObject createBigObject() { return new BigObject(); }
}

// TODO: class BigObject { e.g. private int[] data = new int[1000]; }
