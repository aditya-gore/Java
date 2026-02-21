/**
 * Demonstrates method overloading in Java.
 */
public class MethodOverloadingDemo {
    
    // Overloaded methods - same name, different parameters
    
    // Version 1: Two ints
    public int add(int a, int b) {
        System.out.println("add(int, int) called");
        return a + b;
    }
    
    // Version 2: Three ints
    public int add(int a, int b, int c) {
        System.out.println("add(int, int, int) called");
        return a + b + c;
    }
    
    // Version 3: Two doubles
    public double add(double a, double b) {
        System.out.println("add(double, double) called");
        return a + b;
    }
    
    // Version 4: String concatenation
    public String add(String a, String b) {
        System.out.println("add(String, String) called");
        return a + b;
    }
    
    // Type Promotion in Overloading
    public void typeDemo(int x) {
        System.out.println("typeDemo(int): " + x);
    }
    
    public void typeDemo(long x) {
        System.out.println("typeDemo(long): " + x);
    }
    
    public void typeDemo(float x) {
        System.out.println("typeDemo(float): " + x);
    }
    
    public void typeDemo(double x) {
        System.out.println("typeDemo(double): " + x);
    }
    
    // Autoboxing in Overloading
    public void boxDemo(int x) {
        System.out.println("boxDemo(int): " + x);
    }
    
    public void boxDemo(Integer x) {
        System.out.println("boxDemo(Integer): " + x);
    }
    
    // Varargs in Overloading (lowest priority)
    public void varargsDemo(int x) {
        System.out.println("varargsDemo(int): " + x);
    }
    
    public void varargsDemo(int... x) {
        System.out.println("varargsDemo(int...): " + x.length + " args");
    }
    
    public static void main(String[] args) {
        MethodOverloadingDemo demo = new MethodOverloadingDemo();
        
        System.out.println("=== Method Overloading Demo ===\n");
        
        // Different parameter counts
        System.out.println("--- Different Parameter Counts ---");
        System.out.println("Result: " + demo.add(10, 20));
        System.out.println("Result: " + demo.add(10, 20, 30));
        
        // Different parameter types
        System.out.println("\n--- Different Parameter Types ---");
        System.out.println("Result: " + demo.add(10.5, 20.5));
        System.out.println("Result: " + demo.add("Hello ", "World"));
        
        // Type Promotion
        System.out.println("\n--- Type Promotion ---");
        demo.typeDemo(10);          // Exact match: int
        demo.typeDemo(10L);         // Exact match: long
        demo.typeDemo(10.5f);       // Exact match: float
        demo.typeDemo(10.5);        // Exact match: double
        
        byte b = 5;
        demo.typeDemo(b);           // byte promoted to int
        
        short s = 5;
        demo.typeDemo(s);           // short promoted to int
        
        // Autoboxing - primitive preferred over wrapper
        System.out.println("\n--- Autoboxing Priority ---");
        demo.boxDemo(10);           // Primitive int preferred
        demo.boxDemo(Integer.valueOf(10));  // Wrapper specified
        
        // Varargs - lowest priority
        System.out.println("\n--- Varargs Priority ---");
        demo.varargsDemo(10);       // int version called (more specific)
        demo.varargsDemo(10, 20);   // varargs called (no 2-int version)
        demo.varargsDemo();         // varargs called (no-arg)
        
        // What doesn't make overloading
        System.out.println("\n--- What Doesn't Create Overload ---");
        System.out.println("• Different return type only - NOT overload (compile error)");
        System.out.println("• Different parameter names only - NOT overload (same method)");
        System.out.println("• Different access modifiers only - NOT overload (same method)");
    }
}
