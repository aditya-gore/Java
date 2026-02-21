/**
 * Demonstrates interface default methods and static methods (Java 8+).
 */
public class DefaultMethodDemo {

    public static void main(String[] args) {
        System.out.println("=== Default Methods Demo ===\n");

        Vehicle car = new Car();
        car.start();
        car.stop();
        System.out.println("Wheel count: " + Vehicle.getWheelCount());

        Greetable formal = new FormalGreeter();
        Greetable casual = new CasualGreeter();
        System.out.println(formal.greet("Alice"));
        System.out.println(formal.greetFormal("Bob"));
        System.out.println(casual.greet("Charlie"));
        System.out.println(casual.greetFormal("Diana"));
    }
}

interface Vehicle {
    void start();

    default void stop() {
        System.out.println("  Vehicle stopping");
    }

    static int getWheelCount() {
        return 4;
    }
}

class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("  Car starting");
    }
}

interface Greetable {
    String greet(String name);

    default String greetFormal(String name) {
        return "Dear " + name;
    }
}

class FormalGreeter implements Greetable {
    @Override
    public String greet(String name) {
        return "Good day, " + name;
    }
}

class CasualGreeter implements Greetable {
    @Override
    public String greet(String name) {
        return "Hi, " + name;
    }
}
