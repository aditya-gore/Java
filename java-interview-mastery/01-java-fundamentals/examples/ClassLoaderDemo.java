/**
 * Demonstrates the Class Loader hierarchy in Java.
 * 
 * Java has three built-in class loaders:
 * 1. Bootstrap ClassLoader - Loads core Java classes (java.lang.*, etc.)
 * 2. Extension ClassLoader - Loads extension classes (jre/lib/ext)
 * 3. Application ClassLoader - Loads classes from classpath
 * 
 * To compile: javac ClassLoaderDemo.java
 * To run: java ClassLoaderDemo
 */
public class ClassLoaderDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Class Loader Hierarchy Demo ===\n");
        
        // 1. Get the class loader of this class (Application ClassLoader)
        ClassLoader appLoader = ClassLoaderDemo.class.getClassLoader();
        System.out.println("ClassLoader of ClassLoaderDemo: " + appLoader);
        System.out.println("  Name: " + appLoader.getName());
        
        // 2. Get the Extension ClassLoader (parent of Application)
        ClassLoader extLoader = appLoader.getParent();
        System.out.println("\nParent (Platform ClassLoader): " + extLoader);
        if (extLoader != null) {
            System.out.println("  Name: " + extLoader.getName());
        }
        
        // 3. Bootstrap ClassLoader (parent of Extension) - returns null
        ClassLoader bootstrapLoader = extLoader != null ? extLoader.getParent() : null;
        System.out.println("\nGrandparent (Bootstrap ClassLoader): " + bootstrapLoader);
        System.out.println("  (Returns null because it's implemented in native code)");
        
        // 4. Demonstrate which loader loads which class
        System.out.println("\n=== Which ClassLoader loads which class? ===\n");
        
        // String is loaded by Bootstrap ClassLoader
        System.out.println("String.class loaded by: " + String.class.getClassLoader());
        System.out.println("  (null means Bootstrap ClassLoader)");
        
        // ArrayList is also loaded by Bootstrap ClassLoader
        System.out.println("\nArrayList.class loaded by: " + java.util.ArrayList.class.getClassLoader());
        
        // Our custom class is loaded by Application ClassLoader
        System.out.println("\nClassLoaderDemo.class loaded by: " + ClassLoaderDemo.class.getClassLoader());
        
        // 5. Demonstrate Class.forName() - explicit class loading
        System.out.println("\n=== Dynamic Class Loading ===\n");
        try {
            // This loads the class if not already loaded
            Class<?> clazz = Class.forName("java.util.HashMap");
            System.out.println("Dynamically loaded: " + clazz.getName());
            System.out.println("Loaded by: " + clazz.getClassLoader());
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found!");
        }
        
        // 6. Print classpath
        System.out.println("\n=== Classpath ===\n");
        String classpath = System.getProperty("java.class.path");
        System.out.println("Classpath: " + classpath);
    }
}
