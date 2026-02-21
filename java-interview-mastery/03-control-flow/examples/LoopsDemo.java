/**
 * Demonstrates all types of loops in Java.
 */
public class LoopsDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Java Loops Demo ===\n");
        
        // 1. For Loop
        System.out.println("--- For Loop ---");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // For loop variations
        System.out.println("\nFor loop variations:");
        
        // Countdown
        System.out.print("Countdown: ");
        for (int i = 5; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Step by 2
        System.out.print("Even numbers: ");
        for (int i = 0; i <= 10; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Multiple variables
        System.out.print("Multiple vars: ");
        for (int i = 0, j = 10; i < j; i++, j--) {
            System.out.print("(" + i + "," + j + ") ");
        }
        System.out.println();
        
        // 2. Enhanced For Loop (for-each)
        System.out.println("\n--- Enhanced For Loop ---");
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.print("Array elements: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
        
        String[] names = {"Alice", "Bob", "Charlie"};
        System.out.println("Names:");
        for (String name : names) {
            System.out.println("  - " + name);
        }
        
        // 3. While Loop
        System.out.println("\n--- While Loop ---");
        int count = 1;
        System.out.print("While loop: ");
        while (count <= 5) {
            System.out.print(count + " ");
            count++;
        }
        System.out.println();
        
        // While with unknown iterations
        System.out.print("Powers of 2 less than 100: ");
        int power = 1;
        while (power < 100) {
            System.out.print(power + " ");
            power *= 2;
        }
        System.out.println();
        
        // 4. Do-While Loop
        System.out.println("\n--- Do-While Loop ---");
        int num = 1;
        System.out.print("Do-while: ");
        do {
            System.out.print(num + " ");
            num++;
        } while (num <= 5);
        System.out.println();
        
        // Do-while executes at least once
        int x = 10;
        System.out.println("\nCondition is false but executes once:");
        do {
            System.out.println("  x = " + x + " (executed even though x > 5)");
        } while (x < 5);  // Condition is false!
        
        // 5. Break Statement
        System.out.println("\n--- Break Statement ---");
        System.out.print("Break at 5: ");
        for (int i = 1; i <= 10; i++) {
            if (i > 5) {
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println();
        
        // 6. Continue Statement
        System.out.println("\n--- Continue Statement ---");
        System.out.print("Skip multiples of 3: ");
        for (int i = 1; i <= 10; i++) {
            if (i % 3 == 0) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println();
        
        // 7. Nested Loops
        System.out.println("\n--- Nested Loops ---");
        System.out.println("Multiplication table (1-5):");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
        
        // 8. Labeled Loops
        System.out.println("\n--- Labeled Loops ---");
        System.out.println("Breaking outer loop:");
        outer:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print("(" + i + "," + j + ") ");
                if (i == 2 && j == 2) {
                    System.out.println("<- break outer");
                    break outer;
                }
            }
            System.out.println();
        }
        
        // 9. Infinite Loop (controlled)
        System.out.println("\n--- Controlled Infinite Loop ---");
        int counter = 0;
        while (true) {
            counter++;
            if (counter > 3) {
                System.out.println("Breaking after " + counter + " iterations");
                break;
            }
            System.out.println("Iteration " + counter);
        }
    }
}
