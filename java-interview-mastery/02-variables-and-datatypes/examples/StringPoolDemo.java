/**
 * Demonstrates String Pool, String Immutability, and String comparison.
 */
public class StringPoolDemo {
    
    public static void main(String[] args) {
        System.out.println("=== String Pool Demo ===\n");
        
        // String Pool Basics
        System.out.println("--- String Pool ---");
        
        String s1 = "Hello";           // Goes to String Pool
        String s2 = "Hello";           // Reuses from String Pool
        String s3 = new String("Hello");  // Creates new object on Heap
        
        System.out.println("s1 = \"Hello\" (literal)");
        System.out.println("s2 = \"Hello\" (literal)");
        System.out.println("s3 = new String(\"Hello\") (new object)");
        
        System.out.println("\ns1 == s2: " + (s1 == s2) + " (same pool reference)");
        System.out.println("s1 == s3: " + (s1 == s3) + " (different objects)");
        System.out.println("s1.equals(s3): " + s1.equals(s3) + " (same content)");
        
        // intern() method
        System.out.println("\n--- intern() Method ---");
        
        String s4 = new String("World").intern();
        String s5 = "World";
        
        System.out.println("s4 = new String(\"World\").intern()");
        System.out.println("s5 = \"World\"");
        System.out.println("s4 == s5: " + (s4 == s5) + " (intern returns pool reference)");
        
        // String Immutability
        System.out.println("\n--- String Immutability ---");
        
        String original = "Hello";
        System.out.println("original = \"Hello\"");
        System.out.println("original.hashCode(): " + original.hashCode());
        
        String result = original.concat(" World");  // Creates NEW string
        System.out.println("\noriginal.concat(\" World\") called");
        System.out.println("original: " + original + " (unchanged!)");
        System.out.println("result: " + result);
        
        original = original.concat(" World");  // Reassignment
        System.out.println("\noriginal = original.concat(\" World\")");
        System.out.println("original: " + original);
        System.out.println("original.hashCode(): " + original.hashCode() + " (different!)");
        
        // String methods create new strings
        System.out.println("\n--- String Methods Return New Strings ---");
        
        String str = "Hello World";
        String upper = str.toUpperCase();
        String lower = str.toLowerCase();
        String replaced = str.replace("World", "Java");
        String trimmed = "  spaces  ".trim();
        String sub = str.substring(0, 5);
        
        System.out.println("Original: \"" + str + "\"");
        System.out.println("toUpperCase(): \"" + upper + "\"");
        System.out.println("toLowerCase(): \"" + lower + "\"");
        System.out.println("replace(\"World\", \"Java\"): \"" + replaced + "\"");
        System.out.println("\"  spaces  \".trim(): \"" + trimmed + "\"");
        System.out.println("substring(0, 5): \"" + sub + "\"");
        
        // String Concatenation Performance
        System.out.println("\n--- String Concatenation Performance ---");
        
        // Bad: Creates many intermediate strings
        long startBad = System.currentTimeMillis();
        String badConcat = "";
        for (int i = 0; i < 10000; i++) {
            badConcat += "a";  // New String created each iteration!
        }
        long endBad = System.currentTimeMillis();
        System.out.println("String += in loop (10000 iterations): " + (endBad - startBad) + " ms");
        
        // Good: StringBuilder
        long startGood = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            sb.append("a");
        }
        String goodConcat = sb.toString();
        long endGood = System.currentTimeMillis();
        System.out.println("StringBuilder.append() (10000 iterations): " + (endGood - startGood) + " ms");
        
        // String Comparison
        System.out.println("\n--- String Comparison ---");
        
        String str1 = "Apple";
        String str2 = "Banana";
        String str3 = "apple";
        
        System.out.println("\"Apple\".compareTo(\"Banana\"): " + str1.compareTo(str2));
        System.out.println("\"Apple\".compareToIgnoreCase(\"apple\"): " + str1.compareToIgnoreCase(str3));
        System.out.println("\"Apple\".equalsIgnoreCase(\"apple\"): " + str1.equalsIgnoreCase(str3));
        
        // Null Safety with Strings
        System.out.println("\n--- Null Safety ---");
        
        String nullStr = null;
        String nonNull = "Hello";
        
        // BAD: Can throw NullPointerException
        // nullStr.equals(nonNull);  // NPE!
        
        // GOOD: Put literal/known non-null first
        System.out.println("\"Hello\".equals(nullStr): " + "Hello".equals(nullStr));
        
        // Or use Objects.equals()
        System.out.println("Objects.equals(nullStr, \"Hello\"): " + 
            java.util.Objects.equals(nullStr, "Hello"));
        
        // String Pool Memory Efficiency
        System.out.println("\n--- Memory Efficiency ---");
        System.out.println("String Pool allows multiple references to share the same object.");
        System.out.println("This saves memory when the same string value is used many times.");
        System.out.println("Example: 1000 variables with value \"Hello\" use memory for just 1 String object.");
    }
}
