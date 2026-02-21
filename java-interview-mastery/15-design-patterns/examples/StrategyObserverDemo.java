/**
 * Demonstrates Strategy and Observer patterns.
 */
import java.util.*;

public class StrategyObserverDemo {

    public static void main(String[] args) {
        System.out.println("=== Strategy & Observer Demo ===\n");

        // Strategy: interchangeable algorithms
        System.out.println("--- Strategy ---");
        Sorter sorter = new Sorter(new AscendingSort());
        List<Integer> list = new ArrayList<>(Arrays.asList(3, 1, 4, 1, 5));
        sorter.sort(list);
        System.out.println("  Ascending: " + list);
        sorter.setStrategy(new DescendingSort());
        sorter.sort(list);
        System.out.println("  Descending: " + list);

        // Observer: subject notifies observers on change
        System.out.println("\n--- Observer ---");
        Subject subject = new Subject();
        subject.attach(new ConsoleObserver());
        subject.attach(new CountObserver());
        subject.setState("first");
        subject.setState("second");
    }
}

// --- Strategy ---
interface SortStrategy {
    void sort(List<Integer> list);
}
class AscendingSort implements SortStrategy {
    public void sort(List<Integer> list) { Collections.sort(list); }
}
class DescendingSort implements SortStrategy {
    public void sort(List<Integer> list) { list.sort(Comparator.reverseOrder()); }
}
class Sorter {
    private SortStrategy strategy;
    Sorter(SortStrategy strategy) { this.strategy = strategy; }
    void setStrategy(SortStrategy strategy) { this.strategy = strategy; }
    void sort(List<Integer> list) { strategy.sort(list); }
}

// --- Observer ---
interface Observer {
    void update(String state);
}
class Subject {
    private String state;
    private final List<Observer> observers = new ArrayList<>();
    void attach(Observer o) { observers.add(o); }
    void setState(String state) {
        this.state = state;
        System.out.println("  Subject state: " + state);
        for (Observer o : observers) o.update(state);
    }
}
class ConsoleObserver implements Observer {
    public void update(String state) { System.out.println("    ConsoleObserver received: " + state); }
}
class CountObserver implements Observer {
    private int count;
    public void update(String state) {
        count++;
        System.out.println("    CountObserver (update #" + count + "): " + state);
    }
}
