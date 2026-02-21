/**
 * Exercise 01 Solution: Primitive Type Operations
 */
public class Exercise01Solution {
    
    public static void main(String[] args) {
        System.out.println("=== Primitive Type Operations ===\n");
        
        System.out.println("--- Range Calculations ---");
        System.out.println("Byte range: " + getByteRange());    // 255
        System.out.println("Short range: " + getShortRange());  // 65535
        
        System.out.println("\n--- Safe Casting ---");
        System.out.println("safeCast(100): " + safeCast(100));
        System.out.println("safeCast(3000000000L): " + safeCast(3000000000L));
        System.out.println("safeCast(Long.MAX_VALUE): " + safeCast(Long.MAX_VALUE));
        System.out.println("safeCast(Long.MIN_VALUE): " + safeCast(Long.MIN_VALUE));
        
        System.out.println("\n--- Swap Without Temp ---");
        demonstrateSwap();
    }
    
    public static int getByteRange() {
        // Cast to int before subtraction to avoid overflow
        return (int) Byte.MAX_VALUE - (int) Byte.MIN_VALUE;
        // 127 - (-128) = 255
    }
    
    public static int getShortRange() {
        return (int) Short.MAX_VALUE - (int) Short.MIN_VALUE;
        // 32767 - (-32768) = 65535
    }
    
    public static int safeCast(long value) {
        if (value > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        if (value < Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        return (int) value;
    }
    
    public static void demonstrateSwap() {
        int a = 5;
        int b = 10;
        
        System.out.println("Before: a = " + a + ", b = " + b);
        
        // Method 1: Using XOR (works for any integers, including negative)
        a = a ^ b;  // a = 5 ^ 10 = 15
        b = a ^ b;  // b = 15 ^ 10 = 5
        a = a ^ b;  // a = 15 ^ 5 = 10
        
        System.out.println("After XOR swap: a = " + a + ", b = " + b);
        
        // Reset for arithmetic method
        a = 5;
        b = 10;
        
        // Method 2: Using arithmetic (can overflow for very large numbers)
        a = a + b;  // a = 15
        b = a - b;  // b = 15 - 10 = 5
        a = a - b;  // a = 15 - 5 = 10
        
        System.out.println("After arithmetic swap: a = " + a + ", b = " + b);
    }
}
