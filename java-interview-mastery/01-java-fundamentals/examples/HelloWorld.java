/**
 * The classic Hello World program in Java.
 * 
 * This is typically the first program any Java developer writes.
 * It demonstrates the basic structure of a Java application.
 * 
 * To compile: javac HelloWorld.java
 * To run: java HelloWorld
 */
public class HelloWorld {
    
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        System.out.println("Welcome to Java Interview Mastery!");
        
        // Print Java version information
        System.out.println("\n--- Java Environment Info ---");
        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println("Java Vendor: " + System.getProperty("java.vendor"));
        System.out.println("Java Home: " + System.getProperty("java.home"));
        System.out.println("OS Name: " + System.getProperty("os.name"));
        System.out.println("OS Architecture: " + System.getProperty("os.arch"));
    }
}
