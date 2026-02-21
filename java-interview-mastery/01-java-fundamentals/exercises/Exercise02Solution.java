/**
 * Exercise 02 Solution: Class Loader Investigation
 */
public class Exercise02Solution {
    
    public static void main(String[] args) {
        Exercise02Solution exercise = new Exercise02Solution();
        
        System.out.println("=== Class Loader Hierarchy ===\n");
        exercise.printClassLoaderHierarchy();
        
        System.out.println("\n=== Find Class Loader ===\n");
        exercise.findClassLoader("java.lang.String");
        exercise.findClassLoader("java.util.ArrayList");
        exercise.findClassLoader("Exercise02Solution");
    }
    
    public void printClassLoaderHierarchy() {
        ClassLoader loader = this.getClass().getClassLoader();
        
        while (loader != null) {
            System.out.println("ClassLoader: " + loader.getClass().getName());
            if (loader.getName() != null) {
                System.out.println("  Name: " + loader.getName());
            }
            loader = loader.getParent();
        }
        System.out.println("ClassLoader: null (Bootstrap ClassLoader)");
    }
    
    public void findClassLoader(String className) {
        try {
            Class<?> clazz = Class.forName(className);
            ClassLoader loader = clazz.getClassLoader();
            
            if (loader == null) {
                System.out.println(className + " loaded by: Bootstrap ClassLoader (null)");
            } else {
                System.out.println(className + " loaded by: " + loader.getClass().getName());
            }
        } catch (ClassNotFoundException e) {
            System.out.println("Class not found: " + className);
        }
    }
}
