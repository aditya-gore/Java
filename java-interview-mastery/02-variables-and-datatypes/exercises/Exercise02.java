/**
 * Exercise 02: String Operations
 * 
 * TASK: Complete the methods to practice String operations.
 * 
 * 1. reverseString(): Reverse a string without using StringBuilder.reverse()
 * 2. isPalindrome(): Check if a string is a palindrome (ignoring case and spaces)
 * 3. countVowels(): Count the number of vowels in a string
 * 4. compareStrings(): Demonstrate == vs equals() with various scenarios
 */
public class Exercise02 {
    
    public static void main(String[] args) {
        System.out.println("=== String Operations ===\n");
        
        // Test reverseString
        System.out.println("--- Reverse String ---");
        // System.out.println("Reverse of 'Hello': " + reverseString("Hello"));
        // Expected: "olleH"
        
        // Test isPalindrome
        System.out.println("\n--- Palindrome Check ---");
        // System.out.println("'radar' is palindrome: " + isPalindrome("radar"));
        // System.out.println("'A man a plan a canal Panama' is palindrome: " + 
        //     isPalindrome("A man a plan a canal Panama"));
        
        // Test countVowels
        System.out.println("\n--- Count Vowels ---");
        // System.out.println("Vowels in 'Hello World': " + countVowels("Hello World"));
        // Expected: 3
        
        // Test compareStrings
        System.out.println("\n--- String Comparison ---");
        compareStrings();
    }
    
    /**
     * TODO: Reverse a string without using StringBuilder.reverse()
     * Hint: Use a char array or StringBuilder.append()
     */
    public static String reverseString(String str) {
        // TODO: Implement
        // Option 1: Use char array and swap from both ends
        // Option 2: Build new string character by character
        return "";
    }
    
    /**
     * TODO: Check if a string is a palindrome
     * Should ignore case and spaces
     * "A man a plan a canal Panama" should return true
     */
    public static boolean isPalindrome(String str) {
        // TODO: Implement
        // Step 1: Remove spaces and convert to lowercase
        // Step 2: Compare with reversed version or use two pointers
        return false;
    }
    
    /**
     * TODO: Count the number of vowels (a, e, i, o, u) in a string
     * Should be case-insensitive
     */
    public static int countVowels(String str) {
        // TODO: Implement
        return 0;
    }
    
    /**
     * TODO: Demonstrate the difference between == and equals()
     * Create strings in different ways and compare them
     */
    public static void compareStrings() {
        // TODO: Create these strings and compare:
        // 1. Two string literals with same value
        // 2. One literal and one new String() with same value
        // 3. One literal and one created by concatenation at runtime
        // 4. Two strings using new String() with same value
        
        // Print the results of == and equals() for each pair
    }
}
