/**
 * Demonstrates Wrapper Classes, Autoboxing, and Unboxing in Java.
 */
public class WrapperClassesDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Wrapper Classes Demo ===\n");
        
        // Primitive to Wrapper (Boxing)
        System.out.println("--- Boxing (Primitive → Wrapper) ---");
        
        // Using valueOf() - preferred method
        Integer intObj = Integer.valueOf(100);
        Double doubleObj = Double.valueOf(3.14);
        Boolean boolObj = Boolean.valueOf(true);
        Character charObj = Character.valueOf('A');
        
        System.out.println("Integer.valueOf(100): " + intObj);
        System.out.println("Double.valueOf(3.14): " + doubleObj);
        System.out.println("Boolean.valueOf(true): " + boolObj);
        System.out.println("Character.valueOf('A'): " + charObj);
        
        // Wrapper to Primitive (Unboxing)
        System.out.println("\n--- Unboxing (Wrapper → Primitive) ---");
        
        int intPrim = intObj.intValue();
        double doublePrim = doubleObj.doubleValue();
        boolean boolPrim = boolObj.booleanValue();
        char charPrim = charObj.charValue();
        
        System.out.println("intObj.intValue(): " + intPrim);
        System.out.println("doubleObj.doubleValue(): " + doublePrim);
        System.out.println("boolObj.booleanValue(): " + boolPrim);
        System.out.println("charObj.charValue(): " + charPrim);
        
        // Autoboxing and Auto-unboxing
        System.out.println("\n--- Autoboxing (Automatic) ---");
        
        Integer autoBoxed = 200;           // Autoboxing: int → Integer
        int autoUnboxed = autoBoxed;        // Auto-unboxing: Integer → int
        
        System.out.println("Integer autoBoxed = 200 (autoboxing)");
        System.out.println("int autoUnboxed = autoBoxed (auto-unboxing)");
        
        // Autoboxing in operations
        Integer a = 10;
        Integer b = 20;
        int sum = a + b;  // Both unboxed, added, result is int
        Integer sumObj = a + b;  // Unboxed, added, result autoboxed
        
        System.out.println("Integer a + Integer b = " + sum);
        
        // Parsing Strings
        System.out.println("\n--- Parsing Strings ---");
        
        int parsedInt = Integer.parseInt("123");
        double parsedDouble = Double.parseDouble("3.14159");
        boolean parsedBool = Boolean.parseBoolean("true");
        long parsedLong = Long.parseLong("9876543210");
        
        System.out.println("Integer.parseInt(\"123\"): " + parsedInt);
        System.out.println("Double.parseDouble(\"3.14159\"): " + parsedDouble);
        System.out.println("Boolean.parseBoolean(\"true\"): " + parsedBool);
        System.out.println("Long.parseLong(\"9876543210\"): " + parsedLong);
        
        // Converting to Strings
        System.out.println("\n--- Converting to Strings ---");
        
        String str1 = Integer.toString(456);
        String str2 = String.valueOf(789);
        String str3 = "" + 101112;  // Concatenation (less efficient)
        
        System.out.println("Integer.toString(456): " + str1);
        System.out.println("String.valueOf(789): " + str2);
        System.out.println("\"\" + 101112: " + str3);
        
        // Useful Static Methods
        System.out.println("\n--- Useful Wrapper Methods ---");
        
        System.out.println("Integer.MAX_VALUE: " + Integer.MAX_VALUE);
        System.out.println("Integer.MIN_VALUE: " + Integer.MIN_VALUE);
        System.out.println("Integer.SIZE: " + Integer.SIZE + " bits");
        System.out.println("Integer.BYTES: " + Integer.BYTES + " bytes");
        
        System.out.println("\nInteger.compare(5, 10): " + Integer.compare(5, 10));
        System.out.println("Integer.compare(10, 5): " + Integer.compare(10, 5));
        System.out.println("Integer.compare(5, 5): " + Integer.compare(5, 5));
        
        System.out.println("\nInteger.toBinaryString(10): " + Integer.toBinaryString(10));
        System.out.println("Integer.toHexString(255): " + Integer.toHexString(255));
        System.out.println("Integer.toOctalString(64): " + Integer.toOctalString(64));
        
        // Integer Cache Demonstration (IMPORTANT for interviews!)
        System.out.println("\n--- Integer Cache (Interview Question!) ---");
        
        Integer x = 127;
        Integer y = 127;
        System.out.println("x = 127, y = 127");
        System.out.println("x == y: " + (x == y) + " (cached, same object)");
        
        Integer p = 128;
        Integer q = 128;
        System.out.println("\np = 128, q = 128");
        System.out.println("p == q: " + (p == q) + " (not cached, different objects)");
        System.out.println("p.equals(q): " + p.equals(q) + " (always use equals()!)");
        
        Integer m = -128;
        Integer n = -128;
        System.out.println("\nm = -128, n = -128");
        System.out.println("m == n: " + (m == n) + " (cached, range is -128 to 127)");
        
        // Null Safety
        System.out.println("\n--- Null Safety ---");
        Integer nullInt = null;
        System.out.println("Integer can be null: " + nullInt);
        // int primitive = nullInt;  // Would throw NullPointerException!
        System.out.println("Be careful: unboxing null throws NullPointerException!");
    }
}
