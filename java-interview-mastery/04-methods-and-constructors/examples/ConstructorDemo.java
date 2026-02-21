/**
 * Demonstrates constructors, constructor overloading, and constructor chaining.
 */
public class ConstructorDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Constructor Demo ===\n");
        
        // Constructor Overloading
        System.out.println("--- Constructor Overloading ---");
        Person p1 = new Person();
        Person p2 = new Person("Alice");
        Person p3 = new Person("Bob", 30);
        
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
        
        // Constructor Chaining
        System.out.println("\n--- Constructor Chaining ---");
        Employee e1 = new Employee();
        Employee e2 = new Employee("Alice");
        Employee e3 = new Employee("Bob", "IT");
        Employee e4 = new Employee("Charlie", "HR", 75000);
        
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
        System.out.println(e4);
        
        // Copy Constructor
        System.out.println("\n--- Copy Constructor ---");
        Book original = new Book("Java Guide", "Author A", 29.99);
        Book copy = new Book(original);
        
        System.out.println("Original: " + original);
        System.out.println("Copy: " + copy);
        System.out.println("Are they same object? " + (original == copy));
        
        // Private Constructor (Singleton)
        System.out.println("\n--- Private Constructor (Singleton) ---");
        Database db1 = Database.getInstance();
        Database db2 = Database.getInstance();
        System.out.println("db1 == db2: " + (db1 == db2));  // true - same instance
    }
}

// Basic class with constructor overloading
class Person {
    private String name;
    private int age;
    
    // Default constructor
    public Person() {
        System.out.println("  Person() called");
        this.name = "Unknown";
        this.age = 0;
    }
    
    // One-parameter constructor
    public Person(String name) {
        System.out.println("  Person(String) called");
        this.name = name;
        this.age = 0;
    }
    
    // Two-parameter constructor
    public Person(String name, int age) {
        System.out.println("  Person(String, int) called");
        this.name = name;
        this.age = age;
    }
    
    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

// Class demonstrating constructor chaining with this()
class Employee {
    private String name;
    private String department;
    private double salary;
    
    // Full constructor - all logic here
    public Employee(String name, String department, double salary) {
        System.out.println("  Employee(String, String, double) called");
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
    
    // Chain to full constructor with default salary
    public Employee(String name, String department) {
        this(name, department, 50000.0);
        System.out.println("  -> chained from Employee(String, String)");
    }
    
    // Chain to two-param constructor with default department
    public Employee(String name) {
        this(name, "General");
        System.out.println("  -> chained from Employee(String)");
    }
    
    // Chain to one-param constructor with default name
    public Employee() {
        this("New Employee");
        System.out.println("  -> chained from Employee()");
    }
    
    @Override
    public String toString() {
        return "Employee{name='" + name + "', dept='" + department + "', salary=" + salary + "}";
    }
}

// Class with copy constructor
class Book {
    private String title;
    private String author;
    private double price;
    
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    
    // Copy constructor
    public Book(Book other) {
        this.title = other.title;
        this.author = other.author;
        this.price = other.price;
    }
    
    @Override
    public String toString() {
        return "Book{title='" + title + "', author='" + author + "', price=" + price + "}";
    }
}

// Singleton with private constructor
class Database {
    private static Database instance;
    private String connectionUrl;
    
    // Private constructor prevents external instantiation
    private Database() {
        this.connectionUrl = "jdbc:mysql://localhost:3306/mydb";
        System.out.println("  Database instance created");
    }
    
    // Public method to get the single instance
    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }
    
    public String getConnectionUrl() {
        return connectionUrl;
    }
}
