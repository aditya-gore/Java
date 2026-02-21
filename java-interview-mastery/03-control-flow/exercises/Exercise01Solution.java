/**
 * Exercise 01 Solution: Loop Practice
 */
public class Exercise01Solution {
    
    public static void main(String[] args) {
        System.out.println("=== Loop Practice ===\n");
        
        System.out.println("--- Factorial ---");
        System.out.println("factorial(5) = " + factorial(5));
        System.out.println("factorial(0) = " + factorial(0));
        System.out.println("factorial(10) = " + factorial(10));
        
        System.out.println("\n--- Prime Check ---");
        System.out.println("isPrime(2) = " + isPrime(2));
        System.out.println("isPrime(7) = " + isPrime(7));
        System.out.println("isPrime(12) = " + isPrime(12));
        System.out.println("isPrime(29) = " + isPrime(29));
        
        System.out.println("\n--- Reverse Number ---");
        System.out.println("reverseNumber(12345) = " + reverseNumber(12345));
        System.out.println("reverseNumber(100) = " + reverseNumber(100));
        
        System.out.println("\n--- Sum of Digits ---");
        System.out.println("sumOfDigits(12345) = " + sumOfDigits(12345));
        System.out.println("sumOfDigits(999) = " + sumOfDigits(999));
        
        System.out.println("\n--- Fibonacci ---");
        System.out.print("First 10: ");
        printFibonacci(10);
    }
    
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        
        // Only check odd numbers up to sqrt(n)
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    
    public static int reverseNumber(int n) {
        int reversed = 0;
        while (n != 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n /= 10;
        }
        return reversed;
    }
    
    public static int sumOfDigits(int n) {
        int sum = 0;
        n = Math.abs(n);  // Handle negative numbers
        
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
    
    public static void printFibonacci(int n) {
        if (n <= 0) return;
        
        long a = 0, b = 1;
        
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            long next = a + b;
            a = b;
            b = next;
        }
        System.out.println();
    }
}
