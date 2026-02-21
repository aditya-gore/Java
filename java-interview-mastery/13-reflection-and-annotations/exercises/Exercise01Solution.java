/**
 * Exercise 01 Solution: Inspect class using reflection.
 */
import java.lang.reflect.*;

public class Exercise01Solution {

    public static void main(String[] args) {
        System.out.println("=== Reflection Inspect ===\n");

        inspectClass(String.class);
        System.out.println();
        inspectClass(SampleBean.class);
    }

    static void inspectClass(Class<?> clazz) {
        System.out.println("Class: " + clazz.getSimpleName());
        Class<?> superclass = clazz.getSuperclass();
        if (superclass != null && superclass != Object.class) {
            System.out.println("Superclass: " + superclass.getSimpleName());
        }
        System.out.println("Methods:");
        for (Method m : clazz.getDeclaredMethods()) {
            System.out.println("  - " + m.getName());
        }
        System.out.println("Fields:");
        for (Field f : clazz.getDeclaredFields()) {
            System.out.println("  - " + f.getName());
        }
    }
}

class SampleBean {
    private int id;
    private String name;
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
