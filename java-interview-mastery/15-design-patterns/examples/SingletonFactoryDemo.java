/**
 * Demonstrates Singleton and Factory Method patterns.
 */
public class SingletonFactoryDemo {

    public static void main(String[] args) {
        System.out.println("=== Singleton & Factory Demo ===\n");

        // Singleton: same instance every time
        System.out.println("--- Singleton ---");
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();
        System.out.println("  Same instance: " + (s1 == s2));
        s1.doSomething();

        // Factory Method: create objects without specifying exact class
        System.out.println("\n--- Factory Method ---");
        Animal dog = AnimalFactory.create("dog");
        Animal cat = AnimalFactory.create("cat");
        dog.speak();
        cat.speak();
    }
}

class Singleton {
    private static volatile Singleton instance;

    private Singleton() {
        System.out.println("  Singleton created (once)");
    }

    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }

    public void doSomething() {
        System.out.println("  Singleton doing something");
    }
}

interface Animal {
    void speak();
}

class Dog implements Animal {
    public void speak() { System.out.println("  Woof!"); }
}

class Cat implements Animal {
    public void speak() { System.out.println("  Meow!"); }
}

class AnimalFactory {
    public static Animal create(String type) {
        return switch (type.toLowerCase()) {
            case "dog" -> new Dog();
            case "cat" -> new Cat();
            default -> throw new IllegalArgumentException("Unknown: " + type);
        };
    }
}
