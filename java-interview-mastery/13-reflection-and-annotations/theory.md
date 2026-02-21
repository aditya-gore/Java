# Module 13: Reflection and Annotations

## Table of Contents
- [Reflection API](#reflection-api)
- [Class Object](#class-object)
- [Inspecting Classes](#inspecting-classes)
- [Creating Instances Dynamically](#creating-instances-dynamically)
- [Annotations](#annotations)
- [Custom Annotations](#custom-annotations)
- [Interview Quick Reference](#interview-quick-reference)

---

## Reflection API

Reflection allows examining and modifying program behavior at runtime.

### Getting Class Object
```java
// Method 1: .class syntax
Class<String> clazz1 = String.class;

// Method 2: getClass() on instance
String str = "Hello";
Class<?> clazz2 = str.getClass();

// Method 3: Class.forName()
Class<?> clazz3 = Class.forName("java.lang.String");
```

---

## Inspecting Classes

```java
Class<?> clazz = Person.class;

// Class info
String name = clazz.getName();           // Full name
String simpleName = clazz.getSimpleName(); // Simple name
Package pkg = clazz.getPackage();
Class<?> superclass = clazz.getSuperclass();
Class<?>[] interfaces = clazz.getInterfaces();

// Modifiers
int modifiers = clazz.getModifiers();
boolean isPublic = Modifier.isPublic(modifiers);
boolean isAbstract = Modifier.isAbstract(modifiers);

// Fields
Field[] fields = clazz.getDeclaredFields();  // Including private
Field[] publicFields = clazz.getFields();    // Only public

// Methods
Method[] methods = clazz.getDeclaredMethods();
Method method = clazz.getMethod("methodName", String.class);

// Constructors
Constructor<?>[] constructors = clazz.getDeclaredConstructors();
```

---

## Creating Instances Dynamically

```java
// Using Class.newInstance() (deprecated)
Class<?> clazz = Class.forName("com.example.Person");
Object obj = clazz.getDeclaredConstructor().newInstance();

// Using Constructor
Constructor<?> constructor = clazz.getConstructor(String.class, int.class);
Object person = constructor.newInstance("Alice", 25);

// Accessing private constructor
Constructor<?> privateConstructor = clazz.getDeclaredConstructor();
privateConstructor.setAccessible(true);  // Bypass access check
Object instance = privateConstructor.newInstance();
```

### Invoking Methods
```java
// Get method
Method method = clazz.getMethod("setName", String.class);

// Invoke
Object result = method.invoke(instance, "NewName");

// Private method
Method privateMethod = clazz.getDeclaredMethod("privateMethod");
privateMethod.setAccessible(true);
privateMethod.invoke(instance);
```

### Accessing Fields
```java
Field field = clazz.getDeclaredField("name");
field.setAccessible(true);

// Get value
Object value = field.get(instance);

// Set value
field.set(instance, "NewValue");
```

---

## Annotations

### Built-in Annotations
```java
@Override        // Compile-time check for overriding
@Deprecated      // Mark as deprecated
@SuppressWarnings("unchecked")  // Suppress warnings
@FunctionalInterface  // Ensure exactly one abstract method
@SafeVarargs    // Suppress heap pollution warnings
```

### Annotation Retention
```java
@Retention(RetentionPolicy.SOURCE)   // Discarded at compile time
@Retention(RetentionPolicy.CLASS)    // In .class file, not at runtime
@Retention(RetentionPolicy.RUNTIME)  // Available at runtime via reflection
```

### Annotation Targets
```java
@Target(ElementType.TYPE)           // Class, interface, enum
@Target(ElementType.FIELD)          // Field
@Target(ElementType.METHOD)         // Method
@Target(ElementType.PARAMETER)      // Parameter
@Target(ElementType.CONSTRUCTOR)    // Constructor
@Target(ElementType.LOCAL_VARIABLE) // Local variable
@Target(ElementType.ANNOTATION_TYPE)// Annotation
```

---

## Custom Annotations

```java
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Test {
    String name() default "";
    int priority() default 0;
}

// Usage
public class MyTests {
    @Test(name = "Addition Test", priority = 1)
    public void testAdd() {
        // test code
    }
}

// Processing at runtime
for (Method method : clazz.getDeclaredMethods()) {
    if (method.isAnnotationPresent(Test.class)) {
        Test annotation = method.getAnnotation(Test.class);
        System.out.println("Test: " + annotation.name());
        method.invoke(instance);
    }
}
```

---

## Interview Quick Reference

### Common Questions

**Q1: What is reflection used for?**
- Frameworks (Spring, Hibernate)
- Testing frameworks
- IDEs (auto-complete, debugging)
- Dynamic class loading

**Q2: Drawbacks of reflection?**
- Performance overhead
- Security concerns
- Breaks encapsulation
- No compile-time type checking

**Q3: How to prevent reflection attacks on Singleton?**
```java
private Singleton() {
    if (instance != null) {
        throw new RuntimeException("Use getInstance()");
    }
}
```

**Q4: Difference between getFields() and getDeclaredFields()?**
- `getFields()`: Public fields (including inherited)
- `getDeclaredFields()`: All fields in class (not inherited)

**Q5: Retention policies?**
- SOURCE: Compile-time only (like @Override)
- CLASS: In .class file but not runtime
- RUNTIME: Available via reflection

---

## Next Steps

1. Practice reflection examples
2. Take the quiz
3. Move to Module 14: SOLID Principles
