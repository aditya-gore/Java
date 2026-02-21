/**
 * Demonstrates various class types in Java.
 */
public class ClassTypesDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Class Types Demo ===\n");
        
        // 1. Singleton Pattern
        System.out.println("--- Singleton ---");
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();
        System.out.println("s1 == s2: " + (s1 == s2));  // true
        
        // 2. Immutable Class
        System.out.println("\n--- Immutable Class ---");
        ImmutablePerson person = new ImmutablePerson("Alice", 25);
        System.out.println("Original: " + person);
        ImmutablePerson older = person.withAge(26);
        System.out.println("Modified: " + older);
        System.out.println("Original unchanged: " + person);
        
        // 3. Enum
        System.out.println("\n--- Enum ---");
        Status status = Status.PENDING;
        System.out.println("Status: " + status);
        System.out.println("Description: " + status.getDescription());
        System.out.println("Ordinal: " + status.ordinal());
        
        // 4. Nested Classes
        System.out.println("\n--- Nested Classes ---");
        
        // Static nested class
        Outer.StaticNested staticNested = new Outer.StaticNested();
        staticNested.display();
        
        // Inner class (needs outer instance)
        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();
        inner.display();
        
        // 5. Record (Java 16+)
        System.out.println("\n--- Record (Java 16+) ---");
        Point point = new Point(3, 4);
        System.out.println("Point: " + point);
        System.out.println("x: " + point.x() + ", y: " + point.y());
        System.out.println("Distance from origin: " + point.distanceFromOrigin());
    }
}

// ==================== SINGLETON ====================
class Singleton {
    private static volatile Singleton instance;
    private String data;
    
    private Singleton() {
        this.data = "Singleton Data";
    }
    
    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
    
    public String getData() { return data; }
}

// ==================== IMMUTABLE CLASS ====================
final class ImmutablePerson {
    private final String name;
    private final int age;
    
    public ImmutablePerson(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public String getName() { return name; }
    public int getAge() { return age; }
    
    // Return new instance instead of modifying
    public ImmutablePerson withAge(int newAge) {
        return new ImmutablePerson(this.name, newAge);
    }
    
    @Override
    public String toString() {
        return "ImmutablePerson{name='" + name + "', age=" + age + "}";
    }
}

// ==================== ENUM ====================
enum Status {
    PENDING("Waiting for review"),
    APPROVED("Request approved"),
    REJECTED("Request rejected");
    
    private final String description;
    
    Status(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
}

// ==================== NESTED CLASSES ====================
class Outer {
    private String outerField = "Outer field";
    private static String staticField = "Static field";
    
    // Static nested class
    public static class StaticNested {
        public void display() {
            System.out.println("Static nested accessing: " + staticField);
        }
    }
    
    // Inner class
    public class Inner {
        public void display() {
            System.out.println("Inner class accessing: " + outerField);
        }
    }
}

// ==================== RECORD (Java 16+) ====================
record Point(int x, int y) {
    // Compact constructor for validation
    public Point {
        if (x < 0 || y < 0) {
            throw new IllegalArgumentException("Coordinates must be non-negative");
        }
    }
    
    // Additional method
    public double distanceFromOrigin() {
        return Math.sqrt(x * x + y * y);
    }
}
