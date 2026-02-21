/**
 * Minimal runnable examples for each SOLID principle.
 */
public class SOLIDExamples {

    public static void main(String[] args) {
        System.out.println("=== SOLID Principles Demo ===\n");

        // SRP: Separate classes for separate concerns
        System.out.println("--- SRP: Single Responsibility ---");
        Order order = new Order("ORD-1", 100.0);
        OrderRepository repo = new OrderRepository();
        repo.save(order);
        OrderReport report = new OrderReport();
        report.print(order);

        // OCP: Open for extension (new PaymentMethod), closed for modification
        System.out.println("\n--- OCP: Open/Closed ---");
        PaymentProcessor processor = new PaymentProcessor();
        processor.process(new CreditCardPayment(), 50.0);
        processor.process(new PayPalPayment(), 25.0);

        // LSP: Rectangle and Square substitutable as Shape
        System.out.println("\n--- LSP: Liskov Substitution ---");
        Shape rect = new Rectangle(4, 5);
        Shape square = new Square(4);
        System.out.println("Rectangle area: " + rect.getArea());
        System.out.println("Square area: " + square.getArea());

        // ISP: Small interfaces (Workable, Eatable)
        System.out.println("\n--- ISP: Interface Segregation ---");
        Human human = new Human();
        human.work();
        human.eat();
        Robot robot = new Robot();
        robot.work();

        // DIP: High-level depends on abstraction (Switchable), not concrete Bulb
        System.out.println("\n--- DIP: Dependency Inversion ---");
        Switchable lamp = new LightBulb();
        Switch s = new Switch(lamp);
        s.toggle();
        s.toggle();
    }
}

// --- SRP ---
class Order {
    final String id;
    final double total;
    Order(String id, double total) { this.id = id; this.total = total; }
}
class OrderRepository {
    void save(Order o) { System.out.println("  Saved order " + o.id); }
}
class OrderReport {
    void print(Order o) { System.out.println("  Report: " + o.id + " = $" + o.total); }
}

// --- OCP ---
interface PaymentMethod {
    void pay(double amount);
}
class CreditCardPayment implements PaymentMethod {
    public void pay(double amount) { System.out.println("  Paid by card: $" + amount); }
}
class PayPalPayment implements PaymentMethod {
    public void pay(double amount) { System.out.println("  Paid by PayPal: $" + amount); }
}
class PaymentProcessor {
    void process(PaymentMethod method, double amount) { method.pay(amount); }
}

// --- LSP ---
interface Shape {
    int getArea();
}
class Rectangle implements Shape {
    private final int w, h;
    Rectangle(int w, int h) { this.w = w; this.h = h; }
    public int getArea() { return w * h; }
}
class Square implements Shape {
    private final int side;
    Square(int side) { this.side = side; }
    public int getArea() { return side * side; }
}

// --- ISP ---
interface Workable { void work(); }
interface Eatable { void eat(); }
class Human implements Workable, Eatable {
    public void work() { System.out.println("  Human working"); }
    public void eat() { System.out.println("  Human eating"); }
}
class Robot implements Workable {
    public void work() { System.out.println("  Robot working"); }
}

// --- DIP ---
interface Switchable {
    void turnOn();
    void turnOff();
}
class LightBulb implements Switchable {
    private boolean on;
    public void turnOn() { on = true; System.out.println("  Bulb ON"); }
    public void turnOff() { on = false; System.out.println("  Bulb OFF"); }
}
class Switch {
    private final Switchable device;
    private boolean state;
    Switch(Switchable device) { this.device = device; }
    void toggle() {
        state = !state;
        if (state) device.turnOn(); else device.turnOff();
    }
}
