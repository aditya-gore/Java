/**
 * Exercise 01: Immutable Class
 *
 * TASK: Create an immutable class Person with the following:
 *
 * Requirements:
 * 1. Fields: name (String), birthYear (int) - both set only via constructor
 * 2. No setters; only getters
 * 3. If the class holds mutable references (e.g. a List), make defensive copies
 *    in getter and constructor (this exercise uses only String and int)
 * 4. Class should be final so it cannot be extended and overridden
 *
 * HINT: Make all fields private final; do not expose mutable state.
 */
public class Exercise01 {

    public static void main(String[] args) {
        System.out.println("=== Immutable Person ===\n");

        // TODO: Create an immutable Person and print name and birthYear
        // Person p = new Person("Alice", 1990);
        // System.out.println(p.getName());
        // System.out.println(p.getBirthYear());
    }
}

// TODO: Implement final immutable class Person with name, birthYear
