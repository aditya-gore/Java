/**
 * Demonstrates type casting (widening and narrowing) in Java.
 */
public class TypeCastingDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Type Casting Demo ===\n");
        
        // Widening (Implicit) Casting - Automatic
        System.out.println("--- Widening (Implicit) Casting ---");
        System.out.println("byte → short → int → long → float → double\n");
        
        byte byteVal = 10;
        short shortVal = byteVal;     // byte to short
        int intVal = shortVal;         // short to int
        long longVal = intVal;         // int to long
        float floatVal = longVal;      // long to float
        double doubleVal = floatVal;   // float to double
        
        System.out.println("Original byte: " + byteVal);
        System.out.println("→ short: " + shortVal);
        System.out.println("→ int: " + intVal);
        System.out.println("→ long: " + longVal);
        System.out.println("→ float: " + floatVal);
        System.out.println("→ double: " + doubleVal);
        
        // char to int (widening)
        System.out.println("\nchar to int:");
        char charVal = 'A';
        int charAsInt = charVal;       // char to int
        System.out.println("char 'A' as int: " + charAsInt);
        
        // Narrowing (Explicit) Casting - Manual
        System.out.println("\n--- Narrowing (Explicit) Casting ---");
        System.out.println("double → float → long → int → short → byte\n");
        
        double d = 123.456;
        float f = (float) d;           // double to float
        long l = (long) f;             // float to long (loses decimal)
        int i = (int) l;               // long to int
        short s = (short) i;           // int to short
        byte b = (byte) s;             // short to byte
        
        System.out.println("Original double: " + d);
        System.out.println("→ float: " + f);
        System.out.println("→ long: " + l + " (decimal lost)");
        System.out.println("→ int: " + i);
        System.out.println("→ short: " + s);
        System.out.println("→ byte: " + b);
        
        // Overflow Example
        System.out.println("\n--- Overflow Example ---");
        int bigInt = 130;
        byte smallByte = (byte) bigInt;
        System.out.println("int 130 cast to byte: " + smallByte);
        System.out.println("(130 - 256 = -126, due to byte range overflow)");
        
        int veryBig = 1000;
        byte overflowByte = (byte) veryBig;
        System.out.println("int 1000 cast to byte: " + overflowByte);
        System.out.println("(1000 % 256 = 232, then adjusted for signed: -24)");
        
        // Precision Loss
        System.out.println("\n--- Precision Loss ---");
        long bigLong = 9223372036854775807L;  // Max long
        float asFloat = bigLong;
        System.out.println("Max long: " + bigLong);
        System.out.println("As float: " + asFloat);
        System.out.println("(Precision lost! float has only ~7 digits precision)");
        
        // Truncation vs Rounding
        System.out.println("\n--- Truncation (Not Rounding) ---");
        double decimal1 = 9.1;
        double decimal2 = 9.9;
        System.out.println("(int) 9.1 = " + (int) decimal1 + " (truncated, not rounded)");
        System.out.println("(int) 9.9 = " + (int) decimal2 + " (truncated, not rounded)");
        
        // For rounding, use Math.round()
        System.out.println("\nMath.round(9.1) = " + Math.round(decimal1));
        System.out.println("Math.round(9.9) = " + Math.round(decimal2));
        
        // Expression Type Promotion
        System.out.println("\n--- Expression Type Promotion ---");
        byte b1 = 10;
        byte b2 = 20;
        // byte sum = b1 + b2;  // ERROR! Result is int
        int sum = b1 + b2;       // Correct - bytes are promoted to int in expressions
        byte sumByte = (byte) (b1 + b2);  // Or cast the result
        
        System.out.println("byte + byte requires int or cast");
        System.out.println("b1 + b2 = " + sum);
    }
}
