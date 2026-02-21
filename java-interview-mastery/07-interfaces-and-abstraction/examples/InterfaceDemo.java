import java.util.function.*;

/**
 * Demonstrates interfaces, default methods, and functional interfaces.
 */
public class InterfaceDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Interfaces Demo ===\n");
        
        // 1. Basic interface implementation
        System.out.println("--- Basic Interface ---");
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        
        System.out.println("Circle area: " + circle.area());
        System.out.println("Rectangle area: " + rectangle.area());
        
        // 2. Multiple interface implementation
        System.out.println("\n--- Multiple Interfaces ---");
        Duck duck = new Duck();
        duck.fly();
        duck.swim();
        
        // 3. Default methods
        System.out.println("\n--- Default Methods ---");
        circle.printInfo();  // Uses default method
        
        // 4. Static methods in interface
        System.out.println("\n--- Static Methods ---");
        System.out.println("Shape.getShapeCount(): " + Shape.getShapeCount());
        
        // 5. Functional Interfaces
        System.out.println("\n--- Functional Interfaces ---");
        
        // With lambda
        Calculator add = (a, b) -> a + b;
        Calculator multiply = (a, b) -> a * b;
        
        System.out.println("5 + 3 = " + add.calculate(5, 3));
        System.out.println("5 * 3 = " + multiply.calculate(5, 3));
        
        // 6. Built-in functional interfaces
        System.out.println("\n--- Built-in Functional Interfaces ---");
        
        // Predicate
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("Is 4 even? " + isEven.test(4));
        
        // Function
        Function<String, Integer> length = String::length;
        System.out.println("Length of 'Hello': " + length.apply("Hello"));
        
        // Consumer
        Consumer<String> printer = System.out::println;
        printer.accept("Printed by Consumer");
        
        // Supplier
        Supplier<Double> random = Math::random;
        System.out.println("Random: " + random.get());
    }
}

// ==================== INTERFACES ====================
interface Shape {
    // Abstract method
    double area();
    
    // Default method (Java 8+)
    default void printInfo() {
        System.out.println("This is a shape with area: " + area());
    }
    
    // Static method (Java 8+)
    static int getShapeCount() {
        return 2;  // Just a demo
    }
}

interface Flyable {
    void fly();
}

interface Swimmable {
    void swim();
}

// ==================== IMPLEMENTATIONS ====================
class Circle implements Shape {
    private double radius;
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle implements Shape {
    private double width, height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    @Override
    public double area() {
        return width * height;
    }
}

// Multiple interface implementation
class Duck implements Flyable, Swimmable {
    @Override
    public void fly() {
        System.out.println("Duck is flying");
    }
    
    @Override
    public void swim() {
        System.out.println("Duck is swimming");
    }
}

// ==================== FUNCTIONAL INTERFACE ====================
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}
