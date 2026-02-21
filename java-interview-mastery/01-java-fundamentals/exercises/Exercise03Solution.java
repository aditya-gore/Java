/**
 * Exercise 03 Solution: Memory Analysis
 */
public class Exercise03Solution {
    
    private static String[] retainedStrings;
    
    public static void main(String[] args) {
        System.out.println("=== Memory Analysis Exercise ===\n");
        
        System.out.println("--- Initial Memory State ---");
        printMemoryStats();
        
        System.out.println("\n--- After Creating Objects ---");
        stressMemory();
        printMemoryStats();
        
        System.out.println("\n--- After Releasing References and GC Request ---");
        retainedStrings = null;
        requestGC();
        printMemoryStats();
    }
    
    public static void printMemoryStats() {
        Runtime runtime = Runtime.getRuntime();
        
        long totalMemory = runtime.totalMemory();
        long freeMemory = runtime.freeMemory();
        long usedMemory = totalMemory - freeMemory;
        long maxMemory = runtime.maxMemory();
        
        System.out.println("Total Memory: " + formatBytes(totalMemory));
        System.out.println("Free Memory: " + formatBytes(freeMemory));
        System.out.println("Used Memory: " + formatBytes(usedMemory));
        System.out.println("Max Memory: " + formatBytes(maxMemory));
    }
    
    public static void stressMemory() {
        retainedStrings = new String[100000];
        for (int i = 0; i < retainedStrings.length; i++) {
            retainedStrings[i] = "String number " + i;
        }
        System.out.println("Created " + retainedStrings.length + " string objects\n");
    }
    
    public static void requestGC() {
        System.out.println("Requesting garbage collection...");
        System.gc();
        try { 
            Thread.sleep(100); 
        } catch (InterruptedException e) {
            // Ignore
        }
        System.out.println("GC request completed (may or may not have run)\n");
    }
    
    private static String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        int exp = (int) (Math.log(bytes) / Math.log(1024));
        String pre = "KMGTPE".charAt(exp - 1) + "";
        return String.format("%.2f %sB", bytes / Math.pow(1024, exp), pre);
    }
}
