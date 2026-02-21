/**
 * A simple class to demonstrate bytecode.
 * 
 * After compiling this class, you can view its bytecode using:
 *   javap -c BytecodeExample
 * 
 * For more detailed output:
 *   javap -v BytecodeExample
 * 
 * This will show you the bytecode instructions that the JVM executes.
 * 
 * To compile: javac BytecodeExample.java
 * To view bytecode: javap -c BytecodeExample
 */
public class BytecodeExample {
    
    // This field will show up in the bytecode as a field declaration
    private int value;
    
    // Constructor - look for <init> method in bytecode
    public BytecodeExample(int value) {
        this.value = value;
    }
    
    // Simple addition - look for iadd instruction
    public int add(int a, int b) {
        return a + b;
    }
    
    // Arithmetic operations - demonstrates iload, istore, imul, etc.
    public int calculate(int x) {
        int y = x * 2;      // imul
        int z = y + 10;     // iadd
        return z - 5;       // isub
    }
    
    // Loop - demonstrates goto and comparison instructions
    public int sumUpTo(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }
    
    // Object creation - demonstrates 'new' instruction
    public String createString() {
        return new String("Hello Bytecode");
    }
    
    // Conditional - demonstrates if_icmpge, goto
    public int max(int a, int b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }
    
    // Static method - demonstrates invokestatic
    public static int staticAdd(int a, int b) {
        return a + b;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Bytecode Example ===\n");
        System.out.println("This class is designed to demonstrate Java bytecode.");
        System.out.println("\nTo view the bytecode, run these commands:\n");
        System.out.println("  javac BytecodeExample.java");
        System.out.println("  javap -c BytecodeExample\n");
        System.out.println("For verbose output (including constant pool):");
        System.out.println("  javap -v BytecodeExample\n");
        
        // Run the methods to show they work
        BytecodeExample example = new BytecodeExample(100);
        
        System.out.println("--- Method Results ---");
        System.out.println("add(5, 3) = " + example.add(5, 3));
        System.out.println("calculate(10) = " + example.calculate(10));
        System.out.println("sumUpTo(5) = " + example.sumUpTo(5));
        System.out.println("createString() = " + example.createString());
        System.out.println("max(7, 3) = " + example.max(7, 3));
        System.out.println("staticAdd(2, 8) = " + staticAdd(2, 8));
        
        System.out.println("\n--- Sample Bytecode Output ---");
        System.out.println("The add(int, int) method compiles to:");
        System.out.println("  0: iload_1       // Load first parameter");
        System.out.println("  1: iload_2       // Load second parameter");
        System.out.println("  2: iadd          // Add them");
        System.out.println("  3: ireturn       // Return the result");
    }
}
