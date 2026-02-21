/**
 * Demonstrates all primitive data types in Java.
 */
public class PrimitiveTypes {
    
    public static void main(String[] args) {
        System.out.println("=== Java Primitive Data Types ===\n");
        
        // Integer Types
        System.out.println("--- Integer Types ---");
        byte byteVar = 127;                      // 1 byte
        short shortVar = 32767;                  // 2 bytes
        int intVar = 2147483647;                 // 4 bytes
        long longVar = 9223372036854775807L;     // 8 bytes (note the L suffix)
        
        System.out.println("byte: " + byteVar + " (range: -128 to 127)");
        System.out.println("short: " + shortVar + " (range: -32,768 to 32,767)");
        System.out.println("int: " + intVar + " (range: ~-2.1 billion to ~2.1 billion)");
        System.out.println("long: " + longVar + " (range: ~-9.2 quintillion to ~9.2 quintillion)");
        
        // Floating Point Types
        System.out.println("\n--- Floating Point Types ---");
        float floatVar = 3.14159f;               // 4 bytes (note the f suffix)
        double doubleVar = 3.141592653589793;    // 8 bytes (default for decimals)
        
        System.out.println("float: " + floatVar + " (~7 decimal digits precision)");
        System.out.println("double: " + doubleVar + " (~15 decimal digits precision)");
        
        // Character Type
        System.out.println("\n--- Character Type ---");
        char charVar = 'A';                      // 2 bytes (Unicode)
        char unicodeChar = '\u0041';             // Same as 'A'
        char numericChar = 65;                   // Also 'A' (ASCII/Unicode value)
        
        System.out.println("char: " + charVar);
        System.out.println("unicode char: " + unicodeChar);
        System.out.println("numeric char: " + numericChar);
        System.out.println("char as int: " + (int) charVar);
        
        // Boolean Type
        System.out.println("\n--- Boolean Type ---");
        boolean boolTrue = true;
        boolean boolFalse = false;
        
        System.out.println("boolean true: " + boolTrue);
        System.out.println("boolean false: " + boolFalse);
        
        // Literal Formats (Java 7+)
        System.out.println("\n--- Literal Formats ---");
        int decimal = 100;
        int hex = 0x64;           // Hexadecimal (same as 100)
        int octal = 0144;         // Octal (same as 100)
        int binary = 0b1100100;   // Binary (same as 100)
        int underscored = 1_000_000;  // Underscores for readability
        
        System.out.println("decimal: " + decimal);
        System.out.println("hex (0x64): " + hex);
        System.out.println("octal (0144): " + octal);
        System.out.println("binary (0b1100100): " + binary);
        System.out.println("with underscores (1_000_000): " + underscored);
        
        // Size and Range Information
        System.out.println("\n--- Size and Range ---");
        System.out.println("Byte: " + Byte.MIN_VALUE + " to " + Byte.MAX_VALUE);
        System.out.println("Short: " + Short.MIN_VALUE + " to " + Short.MAX_VALUE);
        System.out.println("Integer: " + Integer.MIN_VALUE + " to " + Integer.MAX_VALUE);
        System.out.println("Long: " + Long.MIN_VALUE + " to " + Long.MAX_VALUE);
        System.out.println("Float: " + Float.MIN_VALUE + " to " + Float.MAX_VALUE);
        System.out.println("Double: " + Double.MIN_VALUE + " to " + Double.MAX_VALUE);
    }
}
