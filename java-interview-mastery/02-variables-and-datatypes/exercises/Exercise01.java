/**
 * Exercise 01: Primitive Type Operations
 * 
 * TASK: Complete the methods to practice working with primitive types.
 * 
 * 1. getRange(): Return the range (max - min) for each integer type
 * 2. safeCast(): Safely cast a long to int, returning Integer.MAX_VALUE if overflow
 * 3. swapWithoutTemp(): Swap two integers without using a temporary variable
 */
public class Exercise01 {
    
    public static void main(String[] args) {
        System.out.println("=== Primitive Type Operations ===\n");
        
        // Test getRange
        System.out.println("--- Range Calculations ---");
        // Expected: Byte range = 255, Short range = 65535
        // System.out.println("Byte range: " + getByteRange());
        // System.out.println("Short range: " + getShortRange());
        
        // Test safeCast
        System.out.println("\n--- Safe Casting ---");
        // System.out.println("safeCast(100): " + safeCast(100));
        // System.out.println("safeCast(Long.MAX_VALUE): " + safeCast(Long.MAX_VALUE));
        
        // Test swapWithoutTemp
        System.out.println("\n--- Swap Without Temp ---");
        int a = 5, b = 10;
        System.out.println("Before: a = " + a + ", b = " + b);
        // TODO: Implement swap and print result
        // swapWithoutTemp(a, b);  // Note: This won't work directly - think why!
    }
    
    /**
     * TODO: Calculate and return the range of byte type (max - min)
     * Hint: Use Byte.MAX_VALUE and Byte.MIN_VALUE
     * Note: Be careful of overflow when subtracting!
     */
    public static int getByteRange() {
        // TODO: Implement
        return 0;
    }
    
    /**
     * TODO: Calculate and return the range of short type (max - min)
     * Hint: Use Short.MAX_VALUE and Short.MIN_VALUE
     */
    public static int getShortRange() {
        // TODO: Implement
        return 0;
    }
    
    /**
     * TODO: Safely cast a long to int
     * If the value is too large/small for int, return MAX_VALUE or MIN_VALUE
     */
    public static int safeCast(long value) {
        // TODO: Implement
        // if (value > Integer.MAX_VALUE) return ???
        // if (value < Integer.MIN_VALUE) return ???
        return 0;
    }
    
    /**
     * TODO: Swap two values without using a temporary variable
     * Hint: Use XOR (^) or arithmetic (+, -)
     * 
     * Example with XOR:
     * a = a ^ b;
     * b = a ^ b;
     * a = a ^ b;
     */
    public static void demonstrateSwap() {
        int a = 5;
        int b = 10;
        
        System.out.println("Before: a = " + a + ", b = " + b);
        
        // TODO: Swap a and b without using temp variable
        
        System.out.println("After: a = " + a + ", b = " + b);
    }
}
