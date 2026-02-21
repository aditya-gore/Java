/**
 * Exercise 01: Reflection - Inspect a Class
 *
 * TASK: Write a method inspectClass(Class<?> clazz) that prints:
 * 1. Simple name of the class
 * 2. Simple name of the superclass (if not Object)
 * 3. Names of all declared methods (getMethodName only)
 * 4. Names of all declared fields
 *
 * Call it from main with a sample class (e.g. String or a small custom class).
 */
import java.lang.reflect.*;

public class Exercise01 {

    public static void main(String[] args) {
        System.out.println("=== Reflection Inspect ===\n");

        // TODO: inspectClass(String.class);
        // TODO: inspectClass(SampleBean.class);
    }

    // TODO: static void inspectClass(Class<?> clazz) { ... }
}

// Sample class to inspect
class SampleBean {
    private int id;
    private String name;
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
