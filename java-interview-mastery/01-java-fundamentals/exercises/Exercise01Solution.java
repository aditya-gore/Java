/**
 * Exercise 01 Solution: Environment Information
 */
public class Exercise01Solution {
    
    public static void main(String[] args) {
        System.out.println("=== System Environment Information ===\n");
        
        // Print Java version
        System.out.println("Java Version: " + System.getProperty("java.version"));
        
        // Print Java vendor
        System.out.println("Java Vendor: " + System.getProperty("java.vendor"));
        
        // Print OS name
        System.out.println("OS Name: " + System.getProperty("os.name"));
        
        // Print user home directory
        System.out.println("User Home: " + System.getProperty("user.home"));
        
        // Print current working directory
        System.out.println("Working Directory: " + System.getProperty("user.dir"));
    }
}
