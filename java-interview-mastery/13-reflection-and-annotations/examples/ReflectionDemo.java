/**
 * Demonstrates reflection: getting Class, inspecting fields/methods, invoking methods.
 */
import java.lang.reflect.*;

public class ReflectionDemo {

    public static void main(String[] args) throws Exception {
        System.out.println("=== Reflection Demo ===\n");

        // 1. Getting Class object
        System.out.println("--- 1. Getting Class ---");
        Class<?> clazz1 = String.class;
        Class<?> clazz2 = "hello".getClass();
        Class<?> clazz3 = Class.forName("java.lang.String");
        System.out.println("  String.class: " + clazz1.getName());
        System.out.println("  getClass(): " + clazz2.getSimpleName());
        System.out.println("  forName: " + clazz3.getName());

        // 2. Inspecting a class
        System.out.println("\n--- 2. Inspecting DemoBean ---");
        Class<?> bean = DemoBean.class;
        System.out.println("  Name: " + bean.getName());
        System.out.println("  Superclass: " + bean.getSuperclass().getSimpleName());

        Field[] fields = bean.getDeclaredFields();
        System.out.println("  Fields: " + fields.length);
        for (Field f : fields) {
            f.setAccessible(true);
            System.out.println("    - " + f.getName() + " (" + f.getType().getSimpleName() + ")");
        }

        Method[] methods = bean.getDeclaredMethods();
        System.out.println("  Methods: " + methods.length);
        for (Method m : methods) {
            if (!m.getName().startsWith("get") && !m.getName().startsWith("set")) continue;
            System.out.println("    - " + m.getName());
        }

        // 3. Create instance and invoke
        System.out.println("\n--- 3. Create Instance & Invoke ---");
        Object obj = bean.getDeclaredConstructor().newInstance();
        Method setName = bean.getMethod("setName", String.class);
        setName.invoke(obj, "Reflection");
        Method getName = bean.getMethod("getName");
        String name = (String) getName.invoke(obj);
        System.out.println("  setName(\"Reflection\") -> getName(): " + name);

        Field idField = bean.getDeclaredField("id");
        idField.setAccessible(true);
        idField.setInt(obj, 42);
        System.out.println("  Set id via reflection: " + idField.get(obj));
    }
}

class DemoBean {
    private int id;
    private String name;

    public DemoBean() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getId() { return id; }
}
