/**
 * Exercise 01 Solution: Immutable Person class.
 */
public class Exercise01Solution {

    public static void main(String[] args) {
        System.out.println("=== Immutable Person ===\n");

        Person p = new Person("Alice", 1990);
        System.out.println("Name: " + p.getName());
        System.out.println("Birth year: " + p.getBirthYear());
    }
}

final class Person {
    private final String name;
    private final int birthYear;

    public Person(String name, int birthYear) {
        this.name = name;
        this.birthYear = birthYear;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }
}
