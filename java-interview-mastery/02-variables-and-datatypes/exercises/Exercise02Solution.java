/**
 * Exercise 02 Solution: String Operations
 */
public class Exercise02Solution {
    
    public static void main(String[] args) {
        System.out.println("=== String Operations ===\n");
        
        System.out.println("--- Reverse String ---");
        System.out.println("Reverse of 'Hello': " + reverseString("Hello"));
        System.out.println("Reverse of 'Java': " + reverseString("Java"));
        
        System.out.println("\n--- Palindrome Check ---");
        System.out.println("'radar' is palindrome: " + isPalindrome("radar"));
        System.out.println("'hello' is palindrome: " + isPalindrome("hello"));
        System.out.println("'A man a plan a canal Panama' is palindrome: " + 
            isPalindrome("A man a plan a canal Panama"));
        System.out.println("'Race Car' is palindrome: " + isPalindrome("Race Car"));
        
        System.out.println("\n--- Count Vowels ---");
        System.out.println("Vowels in 'Hello World': " + countVowels("Hello World"));
        System.out.println("Vowels in 'AEIOU': " + countVowels("AEIOU"));
        System.out.println("Vowels in 'xyz': " + countVowels("xyz"));
        
        System.out.println("\n--- String Comparison ---");
        compareStrings();
    }
    
    public static String reverseString(String str) {
        if (str == null || str.length() <= 1) {
            return str;
        }
        
        // Method 1: Using char array
        char[] chars = str.toCharArray();
        int left = 0;
        int right = chars.length - 1;
        
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }
        
        return new String(chars);
        
        // Method 2: Using StringBuilder (without reverse())
        // StringBuilder sb = new StringBuilder();
        // for (int i = str.length() - 1; i >= 0; i--) {
        //     sb.append(str.charAt(i));
        // }
        // return sb.toString();
    }
    
    public static boolean isPalindrome(String str) {
        if (str == null) {
            return false;
        }
        
        // Remove spaces and convert to lowercase
        String cleaned = str.replaceAll("\\s+", "").toLowerCase();
        
        // Method 1: Two pointer approach
        int left = 0;
        int right = cleaned.length() - 1;
        
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
        
        // Method 2: Compare with reversed
        // return cleaned.equals(reverseString(cleaned));
    }
    
    public static int countVowels(String str) {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        
        int count = 0;
        String vowels = "aeiouAEIOU";
        
        for (int i = 0; i < str.length(); i++) {
            if (vowels.indexOf(str.charAt(i)) != -1) {
                count++;
            }
        }
        
        return count;
        
        // Alternative using regex:
        // return str.replaceAll("[^aeiouAEIOU]", "").length();
    }
    
    public static void compareStrings() {
        // 1. Two string literals with same value
        String s1 = "Hello";
        String s2 = "Hello";
        System.out.println("s1 = \"Hello\", s2 = \"Hello\"");
        System.out.println("  s1 == s2: " + (s1 == s2) + " (same pool reference)");
        System.out.println("  s1.equals(s2): " + s1.equals(s2));
        
        // 2. One literal and one new String()
        String s3 = "Hello";
        String s4 = new String("Hello");
        System.out.println("\ns3 = \"Hello\", s4 = new String(\"Hello\")");
        System.out.println("  s3 == s4: " + (s3 == s4) + " (different objects)");
        System.out.println("  s3.equals(s4): " + s3.equals(s4));
        
        // 3. One literal and one runtime concatenation
        String s5 = "Hello";
        String part = "llo";
        String s6 = "He" + part;  // Runtime concatenation
        System.out.println("\ns5 = \"Hello\", s6 = \"He\" + part (runtime)");
        System.out.println("  s5 == s6: " + (s5 == s6) + " (different objects)");
        System.out.println("  s5.equals(s6): " + s5.equals(s6));
        
        // 4. Compile-time constant concatenation
        String s7 = "Hello";
        String s8 = "He" + "llo";  // Compile-time constant
        System.out.println("\ns7 = \"Hello\", s8 = \"He\" + \"llo\" (compile-time)");
        System.out.println("  s7 == s8: " + (s7 == s8) + " (same pool reference!)");
        System.out.println("  s7.equals(s8): " + s7.equals(s8));
        
        // 5. Two new String()
        String s9 = new String("Hello");
        String s10 = new String("Hello");
        System.out.println("\ns9 = new String(\"Hello\"), s10 = new String(\"Hello\")");
        System.out.println("  s9 == s10: " + (s9 == s10) + " (different heap objects)");
        System.out.println("  s9.equals(s10): " + s9.equals(s10));
        
        // 6. Using intern()
        String s11 = new String("Hello").intern();
        String s12 = "Hello";
        System.out.println("\ns11 = new String(\"Hello\").intern(), s12 = \"Hello\"");
        System.out.println("  s11 == s12: " + (s11 == s12) + " (intern returns pool reference)");
        System.out.println("  s11.equals(s12): " + s11.equals(s12));
    }
}
