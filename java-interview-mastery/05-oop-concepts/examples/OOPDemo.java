/**
 * Comprehensive OOP demonstration covering all four pillars.
 */
public class OOPDemo {
    
    public static void main(String[] args) {
        System.out.println("=== OOP Concepts Demo ===\n");
        
        // 1. Encapsulation
        System.out.println("--- 1. ENCAPSULATION ---");
        BankAccount account = new BankAccount("John", 1000);
        System.out.println("Initial balance: $" + account.getBalance());
        account.deposit(500);
        System.out.println("After deposit: $" + account.getBalance());
        account.withdraw(200);
        System.out.println("After withdraw: $" + account.getBalance());
        // account.balance = -1000;  // ERROR! Field is private (encapsulated)
        
        // 2. Inheritance
        System.out.println("\n--- 2. INHERITANCE ---");
        Dog dog = new Dog("Buddy", 3);
        Cat cat = new Cat("Whiskers", 2);
        
        dog.eat();    // Inherited from Animal
        dog.sleep();  // Inherited from Animal
        dog.bark();   // Dog-specific
        
        cat.eat();    // Inherited from Animal
        cat.meow();   // Cat-specific
        
        // 3. Polymorphism
        System.out.println("\n--- 3. POLYMORPHISM ---");
        
        // Runtime Polymorphism - parent reference, child objects
        Animal[] animals = {
            new Dog("Rex", 4),
            new Cat("Luna", 1),
            new Dog("Max", 2)
        };
        
        System.out.println("Polymorphic behavior:");
        for (Animal animal : animals) {
            animal.makeSound();  // Different behavior based on actual type
        }
        
        // 4. Abstraction
        System.out.println("\n--- 4. ABSTRACTION ---");
        
        // Cannot instantiate abstract class: Shape shape = new Shape();
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);
        
        System.out.println("Circle area: " + circle.calculateArea());
        System.out.println("Rectangle area: " + rectangle.calculateArea());
        
        circle.display();
        rectangle.display();
        
        // 5. Composition vs Inheritance
        System.out.println("\n--- 5. COMPOSITION ---");
        Car car = new Car("Toyota Camry", new Engine(200), new Wheel("Michelin"));
        car.start();
        car.drive();
        car.stop();
    }
}

// ==================== ENCAPSULATION ====================
class BankAccount {
    private String owner;      // Private - hidden
    private double balance;    // Private - hidden
    
    public BankAccount(String owner, double initialBalance) {
        this.owner = owner;
        this.balance = initialBalance >= 0 ? initialBalance : 0;
    }
    
    // Public getter
    public double getBalance() {
        return balance;
    }
    
    // Public methods with validation
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

// ==================== INHERITANCE & POLYMORPHISM ====================
class Animal {
    protected String name;
    protected int age;
    
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void eat() {
        System.out.println(name + " is eating");
    }
    
    public void sleep() {
        System.out.println(name + " is sleeping");
    }
    
    // Method to be overridden (polymorphism)
    public void makeSound() {
        System.out.println(name + " makes a sound");
    }
}

class Dog extends Animal {
    
    public Dog(String name, int age) {
        super(name, age);
    }
    
    public void bark() {
        System.out.println(name + " says: Woof!");
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " (Dog) says: Woof Woof!");
    }
}

class Cat extends Animal {
    
    public Cat(String name, int age) {
        super(name, age);
    }
    
    public void meow() {
        System.out.println(name + " says: Meow!");
    }
    
    @Override
    public void makeSound() {
        System.out.println(name + " (Cat) says: Meow Meow!");
    }
}

// ==================== ABSTRACTION ====================
abstract class Shape {
    protected String color;
    
    public Shape() {
        this.color = "undefined";
    }
    
    // Abstract method - must be implemented by subclasses
    public abstract double calculateArea();
    
    // Concrete method - inherited by subclasses
    public void display() {
        System.out.println("This is a " + color + " " + 
            this.getClass().getSimpleName() + " with area " + calculateArea());
    }
}

class Circle extends Shape {
    private double radius;
    
    public Circle(double radius) {
        this.radius = radius;
        this.color = "red";
    }
    
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private double width;
    private double height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
        this.color = "blue";
    }
    
    @Override
    public double calculateArea() {
        return width * height;
    }
}

// ==================== COMPOSITION ====================
class Engine {
    private int horsepower;
    
    public Engine(int horsepower) {
        this.horsepower = horsepower;
    }
    
    public void start() {
        System.out.println("Engine (" + horsepower + "HP) starting...");
    }
    
    public void stop() {
        System.out.println("Engine stopping...");
    }
}

class Wheel {
    private String brand;
    
    public Wheel(String brand) {
        this.brand = brand;
    }
    
    public void rotate() {
        System.out.println(brand + " wheels rotating");
    }
}

class Car {
    private String model;
    private Engine engine;  // HAS-A Engine (composition)
    private Wheel wheel;    // HAS-A Wheel (composition)
    
    public Car(String model, Engine engine, Wheel wheel) {
        this.model = model;
        this.engine = engine;
        this.wheel = wheel;
    }
    
    public void start() {
        System.out.println(model + " starting...");
        engine.start();  // Delegate to Engine
    }
    
    public void drive() {
        wheel.rotate();  // Delegate to Wheel
        System.out.println(model + " is driving");
    }
    
    public void stop() {
        System.out.println(model + " stopping...");
        engine.stop();
    }
}
