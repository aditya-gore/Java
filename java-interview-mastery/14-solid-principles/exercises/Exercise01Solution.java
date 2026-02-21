/**
 * Exercise 01 Solution: SRP refactor - separate validator, repository, notification.
 */
public class Exercise01Solution {

    public static void main(String[] args) {
        System.out.println("=== SRP Refactor ===\n");

        OrderValidator validator = new OrderValidator();
        OrderRepository repo = new OrderRepository();
        NotificationService notification = new NotificationService();
        OrderService service = new OrderService(validator, repo, notification);
        Order order = new Order("ORD-1", 50.0);
        service.processOrder(order);
    }
}

class Order {
    String id;
    double amount;
    Order(String id, double amount) { this.id = id; this.amount = amount; }
}

class OrderValidator {
    void validate(Order order) {
        if (order.amount <= 0) throw new IllegalArgumentException("Invalid amount");
    }
}

class OrderRepository {
    void save(Order order) {
        System.out.println("Saving " + order.id);
    }
}

class NotificationService {
    void notify(Order order) {
        System.out.println("Notifying: Order " + order.id + " processed");
    }
}

class OrderService {
    private final OrderValidator validator;
    private final OrderRepository repo;
    private final NotificationService notification;

    OrderService(OrderValidator validator, OrderRepository repo, NotificationService notification) {
        this.validator = validator;
        this.repo = repo;
        this.notification = notification;
    }

    void processOrder(Order order) {
        validator.validate(order);
        repo.save(order);
        notification.notify(order);
    }
}
