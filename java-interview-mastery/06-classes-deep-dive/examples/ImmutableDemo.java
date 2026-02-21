/**
 * Demonstrates an immutable class: final class, private final fields,
 * no setters, defensive copy for mutable field.
 */
import java.util.*;

public class ImmutableDemo {

    public static void main(String[] args) {
        System.out.println("=== Immutable Class Demo ===\n");

        List<String> hobbies = new ArrayList<>();
        hobbies.add("Reading");
        hobbies.add("Coding");
        ImmutablePerson p = new ImmutablePerson("Alice", 30, hobbies);
        System.out.println("Person: " + p.getName() + ", " + p.getAge());
        System.out.println("Hobbies: " + p.getHobbies());

        // Original list unchanged from outside; getter returns a copy
        hobbies.add("Gaming");
        System.out.println("After modifying original list: " + p.getHobbies());

        // "with" style modification returns new instance
        ImmutablePerson p2 = p.withAge(31);
        System.out.println("New person with age 31: " + p2.getName() + ", " + p2.getAge());
    }
}

final class ImmutablePerson {
    private final String name;
    private final int age;
    private final List<String> hobbies;

    public ImmutablePerson(String name, int age, List<String> hobbies) {
        this.name = name;
        this.age = age;
        this.hobbies = new ArrayList<>(hobbies);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public List<String> getHobbies() {
        return new ArrayList<>(hobbies);
    }

    public ImmutablePerson withAge(int newAge) {
        return new ImmutablePerson(this.name, newAge, this.hobbies);
    }
}
