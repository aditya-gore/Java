/**
 * Exercise 01 Solution: Greeter interface with default method.
 */
public class Exercise01Solution {

    public static void main(String[] args) {
        System.out.println("=== Greeter Interface ===\n");

        Greeter g = new SimpleGreeter();
        System.out.println(g.greet("Alice"));
        System.out.println(g.greetFormal("Bob"));
    }
}

interface Greeter {
    String greet(String name);

    default String greetFormal(String name) {
        return "Dear " + name;
    }
}

class SimpleGreeter implements Greeter {
    @Override
    public String greet(String name) {
        return "Hello, " + name;
    }
}
