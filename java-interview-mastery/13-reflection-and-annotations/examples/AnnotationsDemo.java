/**
 * Demonstrates built-in and custom annotations, and reading them via reflection.
 */
import java.lang.annotation.*;
import java.lang.reflect.*;

public class AnnotationsDemo {

    public static void main(String[] args) throws Exception {
        System.out.println("=== Annotations Demo ===\n");

        Class<?> clazz = Document.class;

        // Class-level annotation
        if (clazz.isAnnotationPresent(Author.class)) {
            Author author = clazz.getAnnotation(Author.class);
            System.out.println("Document @Author: " + author.value() + ", year=" + author.year());
        }

        // Method-level annotations
        for (Method m : clazz.getDeclaredMethods()) {
            if (m.isAnnotationPresent(Deprecated.class)) {
                System.out.println("Deprecated method: " + m.getName());
            }
        }

        // Field-level
        for (Field f : clazz.getDeclaredFields()) {
            if (f.isAnnotationPresent(Required.class)) {
                System.out.println("Required field: " + f.getName());
            }
        }
    }
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface Author {
    String value();
    int year() default 2024;
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Required {}

@Author(value = "Java Course", year = 2024)
class Document {
    @Required
    private String title;

    private String content;

    @Deprecated
    public void oldMethod() {}
}
