/**
 * Exercise 01: Loop Practice
 * 
 * TASK: Implement the following methods using loops.
 */
public class Exercise01 {
    
    public static void main(String[] args) {
        System.out.println("=== Loop Practice ===\n");
        
        // Test factorial
        System.out.println("--- Factorial ---");
        // System.out.println("factorial(5) = " + factorial(5));  // Expected: 120
        // System.out.println("factorial(0) = " + factorial(0));  // Expected: 1
        
        // Test isPrime
        System.out.println("\n--- Prime Check ---");
        // System.out.println("isPrime(7) = " + isPrime(7));    // Expected: true
        // System.out.println("isPrime(12) = " + isPrime(12));  // Expected: false
        
        // Test reverseNumber
        System.out.println("\n--- Reverse Number ---");
        // System.out.println("reverseNumber(12345) = " + reverseNumber(12345));  // Expected: 54321
        
        // Test sumOfDigits
        System.out.println("\n--- Sum of Digits ---");
        // System.out.println("sumOfDigits(12345) = " + sumOfDigits(12345));  // Expected: 15
        
        // Test printFibonacci
        System.out.println("\n--- Fibonacci ---");
        // printFibonacci(10);  // Expected: 0 1 1 2 3 5 8 13 21 34
    }
    
    /**
     * TODO: Calculate factorial of n using a loop
     * factorial(5) = 5 * 4 * 3 * 2 * 1 = 120
     * factorial(0) = 1
     */
    public static long factorial(int n) {
        // TODO: Implement
        return 0;
    }
    
    /**
     * TODO: Check if a number is prime
     * A prime number is only divisible by 1 and itself
     * Hint: Check divisibility from 2 to sqrt(n)
     */
    public static boolean isPrime(int n) {
        // TODO: Implement
        return false;
    }
    
    /**
     * TODO: Reverse a number
     * reverseNumber(12345) = 54321
     * Hint: Use modulo (%) and division (/)
     */
    public static int reverseNumber(int n) {
        // TODO: Implement
        return 0;
    }
    
    /**
     * TODO: Calculate sum of digits
     * sumOfDigits(12345) = 1 + 2 + 3 + 4 + 5 = 15
     */
    public static int sumOfDigits(int n) {
        // TODO: Implement
        return 0;
    }
    
    /**
     * TODO: Print first n Fibonacci numbers
     * Fibonacci: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, ...
     * Each number is sum of previous two
     */
    public static void printFibonacci(int n) {
        // TODO: Implement
    }
}
