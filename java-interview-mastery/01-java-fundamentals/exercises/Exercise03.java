/**
 * Exercise 03: Memory Analysis
 * 
 * TASK: Complete the methods to analyze JVM memory usage.
 * 
 * 1. printMemoryStats(): Print current memory usage (total, free, used, max)
 * 2. stressMemory(): Create many objects and observe memory changes
 * 3. requestGC(): Request garbage collection and show before/after memory
 * 
 * HINTS:
 * - Use Runtime.getRuntime() to get memory information
 * - runtime.totalMemory() - current heap size
 * - runtime.freeMemory() - free memory in heap
 * - runtime.maxMemory() - maximum heap size
 * - System.gc() - request garbage collection (just a suggestion to JVM)
 */
public class Exercise03 {
    
    public static void main(String[] args) {
        System.out.println("=== Memory Analysis Exercise ===\n");
        
        System.out.println("--- Initial Memory State ---");
        printMemoryStats();
        
        System.out.println("\n--- After Creating Objects ---");
        stressMemory();
        printMemoryStats();
        
        System.out.println("\n--- After GC Request ---");
        requestGC();
        printMemoryStats();
    }
    
    public static void printMemoryStats() {
        // TODO: Get Runtime instance
        // Runtime runtime = ???;
        
        // TODO: Calculate and print:
        // - Total Memory (current heap size)
        // - Free Memory
        // - Used Memory (total - free)
        // - Max Memory
        
        // long totalMemory = ???;
        // long freeMemory = ???;
        // long usedMemory = ???;
        // long maxMemory = ???;
        
        // System.out.println("Total Memory: " + formatBytes(totalMemory));
        // System.out.println("Free Memory: " + formatBytes(freeMemory));
        // System.out.println("Used Memory: " + formatBytes(usedMemory));
        // System.out.println("Max Memory: " + formatBytes(maxMemory));
    }
    
    public static void stressMemory() {
        // TODO: Create an array of 100,000 strings
        // This will allocate memory on the heap
        
        // String[] strings = new String[100000];
        // for (int i = 0; i < strings.length; i++) {
        //     strings[i] = "String number " + i;
        // }
        // System.out.println("Created " + strings.length + " string objects");
    }
    
    public static void requestGC() {
        // TODO: Request garbage collection
        // Note: This is just a suggestion - JVM may ignore it
        
        // System.gc();
        // try { Thread.sleep(100); } catch (InterruptedException e) {}
    }
    
    private static String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        String pre = "KMGTPE".charAt(exp - 1) + "";
        return String.format("%.2f %sB", bytes / Math.pow(1024, exp), pre);
    }
}
