/**
 * Exercise 01 Solution: Heap vs stack illustration.
 */
public class Exercise01Solution {

    public static void main(String[] args) {
        System.out.println("=== Heap vs Stack ===\n");

        int primitive = getPrimitive();
        BigObject ref = createBigObject();

        System.out.println("primitive (stack only, value): " + primitive);
        System.out.println("ref (reference on stack -> BigObject on heap): " + ref);
    }

    static int getPrimitive() {
        return 42;
    }

    static BigObject createBigObject() {
        return new BigObject();
    }
}

class BigObject {
    private final int[] data = new int[1000];
}
