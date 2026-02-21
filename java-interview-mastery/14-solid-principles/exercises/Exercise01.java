/**
 * Exercise 01: Single Responsibility Refactor
 *
 * TASK: The class OrderService below does too much: it validates, saves,
 * and sends a notification. Refactor so that:
 * 1. OrderService only coordinates (e.g. validate, then save, then notify).
 * 2. Validation logic is in a separate class (e.g. OrderValidator).
 * 3. Persistence is in a separate class (e.g. OrderRepository).
 * 4. Notification is in a separate class (e.g. NotificationService).
 *
 * Keep the same behavior: in main, create OrderService with the new
 * dependencies and call processOrder(order).
 */
public class Exercise01 {

    public static void main(String[] args) {
        System.out.println("=== SRP Refactor ===\n");

        // TODO: OrderValidator validator = new OrderValidator();
        // OrderRepository repo = new OrderRepository();
        // NotificationService notification = new NotificationService();
        // OrderService service = new OrderService(validator, repo, notification);
        // Order order = new Order("ORD-1", 50.0);
        // service.processOrder(order);
    }
}

// Simplified Order for the exercise
class Order {
    String id;
    double amount;
    Order(String id, double amount) { this.id = id; this.amount = amount; }
}

// TODO: Refactor this class - move validation, save, notify to separate classes
class OrderService {
    void processOrder(Order order) {
        if (order.amount <= 0) throw new IllegalArgumentException("Invalid amount");
        System.out.println("Saving " + order.id);
        System.out.println("Notifying: Order " + order.id + " processed");
    }
}
