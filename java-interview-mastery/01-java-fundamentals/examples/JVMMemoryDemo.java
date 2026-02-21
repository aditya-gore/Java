/**
 * Demonstrates JVM Memory Areas and basic memory operations.
 * 
 * JVM Memory is divided into:
 * - Heap: Where objects are stored (shared across threads)
 * - Stack: Where method calls and local variables are stored (per thread)
 * - Method Area: Where class metadata is stored (shared)
 * 
 * To compile: javac JVMMemoryDemo.java
 * To run: java JVMMemoryDemo
 * To run with custom heap size: java -Xms256m -Xmx512m JVMMemoryDemo
 */
public class JVMMemoryDemo {
    
    // Static variable - stored in Method Area (Metaspace in Java 8+)
    private static final String STATIC_CONSTANT = "I'm in Method Area";
    private static int staticCounter = 0;
    
    // Instance variable - stored on the Heap (as part of object)
    private String instanceVariable;
    
    public JVMMemoryDemo(String value) {
        this.instanceVariable = value;
        staticCounter++;
    }
    
    public void demonstrateStack() {
        // Local variables - stored on the Stack
        int localVar1 = 10;        // Primitive on stack
        int localVar2 = 20;        // Primitive on stack
        int sum = localVar1 + localVar2;  // Computation on stack
        
        // Reference variable on stack, but object on heap
        String localString = new String("Hello");
        
        System.out.println("Local variables (on Stack):");
        System.out.println("  localVar1 = " + localVar1);
        System.out.println("  localVar2 = " + localVar2);
        System.out.println("  sum = " + sum);
        System.out.println("  localString reference (on Stack) points to String object (on Heap)");
    }
    
    public static void main(String[] args) {
        System.out.println("=== JVM Memory Areas Demo ===\n");
        
        // Get Runtime instance to access memory information
        Runtime runtime = Runtime.getRuntime();
        
        // Print memory information
        System.out.println("--- Memory Information ---");
        System.out.println("Max Memory (Heap): " + formatBytes(runtime.maxMemory()));
        System.out.println("Total Memory (Current Heap Size): " + formatBytes(runtime.totalMemory()));
        System.out.println("Free Memory: " + formatBytes(runtime.freeMemory()));
        System.out.println("Used Memory: " + formatBytes(runtime.totalMemory() - runtime.freeMemory()));
        System.out.println("Available Processors: " + runtime.availableProcessors());
        
        // Demonstrate Method Area (static variables)
        System.out.println("\n--- Method Area (Static Variables) ---");
        System.out.println("Static constant: " + STATIC_CONSTANT);
        System.out.println("Static counter before objects: " + staticCounter);
        
        // Create objects on the Heap
        System.out.println("\n--- Heap (Object Creation) ---");
        JVMMemoryDemo obj1 = new JVMMemoryDemo("Object 1");
        JVMMemoryDemo obj2 = new JVMMemoryDemo("Object 2");
        JVMMemoryDemo obj3 = new JVMMemoryDemo("Object 3");
        
        System.out.println("Created 3 objects on the Heap");
        System.out.println("Static counter after objects: " + staticCounter);
        System.out.println("obj1.instanceVariable: " + obj1.instanceVariable);
        System.out.println("obj2.instanceVariable: " + obj2.instanceVariable);
        
        // Memory after object creation
        System.out.println("\n--- Memory After Object Creation ---");
        System.out.println("Used Memory: " + formatBytes(runtime.totalMemory() - runtime.freeMemory()));
        
        // Demonstrate Stack
        System.out.println("\n--- Stack (Local Variables) ---");
        obj1.demonstrateStack();
        
        // Demonstrate method call stack
        System.out.println("\n--- Method Call Stack ---");
        methodA();
        
        // Suggest garbage collection
        System.out.println("\n--- Garbage Collection Request ---");
        obj1 = null;
        obj2 = null;
        obj3 = null;
        System.out.println("Set all references to null");
        
        System.out.println("Requesting garbage collection...");
        System.gc();  // This is just a suggestion to JVM
        
        try {
            Thread.sleep(100);  // Give GC a moment
        } catch (InterruptedException e) {
            // Ignore
        }
        
        System.out.println("Memory after GC suggestion:");
        System.out.println("Used Memory: " + formatBytes(runtime.totalMemory() - runtime.freeMemory()));
        System.out.println("(Note: GC may or may not have run - it's just a suggestion)");
    }
    
    private static void methodA() {
        System.out.println("In methodA() - Stack frame created for methodA");
        methodB();
        System.out.println("Back in methodA() - methodB's frame is popped");
    }
    
    private static void methodB() {
        System.out.println("  In methodB() - Stack frame created for methodB");
        methodC();
        System.out.println("  Back in methodB() - methodC's frame is popped");
    }
    
    private static void methodC() {
        System.out.println("    In methodC() - Stack frame created for methodC");
        System.out.println("    Current stack: main -> methodA -> methodB -> methodC");
    }
    
    private static String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        String pre = "KMGTPE".charAt(exp - 1) + "";
        return String.format("%.2f %sB", bytes / Math.pow(1024, exp), pre);
    }
}
