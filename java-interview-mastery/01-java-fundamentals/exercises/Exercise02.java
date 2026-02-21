/**
 * Exercise 02: Class Loader Investigation
 * 
 * TASK: Complete the methods to explore the class loader hierarchy.
 * 
 * 1. printClassLoaderHierarchy(): Print the class loader of this class
 *    and traverse up to the Bootstrap loader (which returns null)
 * 
 * 2. findClassLoader(): Given a class name as string, load the class
 *    dynamically and print which class loader loaded it
 * 
 * HINTS:
 * - Use getClass().getClassLoader() or ClassName.class.getClassLoader()
 * - Use getParent() to get parent class loader
 * - Use Class.forName() for dynamic loading
 * - Bootstrap ClassLoader returns null
 */
public class Exercise02 {
    
    public static void main(String[] args) {
        Exercise02 exercise = new Exercise02();
        
        System.out.println("=== Class Loader Hierarchy ===\n");
        exercise.printClassLoaderHierarchy();
        
        System.out.println("\n=== Find Class Loader ===\n");
        exercise.findClassLoader("java.lang.String");
        exercise.findClassLoader("java.util.ArrayList");
        exercise.findClassLoader("Exercise02");
    }
    
    public void printClassLoaderHierarchy() {
        // TODO: Get the class loader of this class
        // ClassLoader loader = ???;
        
        // TODO: Loop through the hierarchy until you reach null (Bootstrap)
        // Print each class loader's name
        // while (???) {
        //     System.out.println("ClassLoader: " + ???);
        //     loader = ???;
        // }
        // System.out.println("ClassLoader: null (Bootstrap ClassLoader)");
    }
    
    public void findClassLoader(String className) {
        // TODO: Use Class.forName() to load the class dynamically
        // TODO: Print which class loader loaded it
        // TODO: Handle ClassNotFoundException
        
        // try {
        //     Class<?> clazz = ???;
        //     ClassLoader loader = ???;
        //     System.out.println(className + " loaded by: " + ???);
        // } catch (???) {
        //     System.out.println("Class not found: " + className);
        // }
    }
}
