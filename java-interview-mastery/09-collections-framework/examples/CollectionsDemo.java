/**
 * Demonstrates List, Set, and Map usage from the Collections Framework.
 */
import java.util.*;

public class CollectionsDemo {

    public static void main(String[] args) {
        System.out.println("=== Collections Framework Demo ===\n");

        // 1. List - ArrayList (ordered, duplicates allowed)
        System.out.println("--- 1. ArrayList ---");
        List<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Orange");
        list.add(1, "Grape");
        System.out.println("List: " + list);
        System.out.println("get(0): " + list.get(0));
        list.remove("Banana");
        System.out.println("After remove Banana: " + list);

        // 2. LinkedList - addFirst, addLast
        System.out.println("\n--- 2. LinkedList ---");
        LinkedList<String> linked = new LinkedList<>();
        linked.addFirst("First");
        linked.addLast("Middle");
        linked.addLast("Last");
        System.out.println("LinkedList: " + linked);
        System.out.println("removeFirst: " + linked.removeFirst());

        // 3. Set - HashSet (no duplicates, no order)
        System.out.println("\n--- 3. HashSet ---");
        Set<String> set = new HashSet<>();
        set.add("Apple");
        set.add("Banana");
        set.add("Apple");
        set.add("Orange");
        System.out.println("Set (no duplicates): " + set);
        System.out.println("size: " + set.size());

        // 4. TreeSet (sorted)
        System.out.println("\n--- 4. TreeSet (sorted) ---");
        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(5);
        treeSet.add(2);
        treeSet.add(8);
        treeSet.add(1);
        System.out.println("TreeSet: " + treeSet);

        // 5. Map - HashMap
        System.out.println("\n--- 5. HashMap ---");
        Map<String, Integer> map = new HashMap<>();
        map.put("Alice", 25);
        map.put("Bob", 30);
        map.put("Charlie", 25);
        System.out.println("Map: " + map);
        System.out.println("Alice's age: " + map.get("Alice"));
        System.out.println("Contains Bob: " + map.containsKey("Bob"));

        // 6. Iteration
        System.out.println("\n--- 6. Iteration ---");
        System.out.print("List for-each: ");
        for (String s : list) System.out.print(s + " ");
        System.out.println();
        System.out.print("Map entries: ");
        map.forEach((k, v) -> System.out.print(k + "=" + v + " "));
        System.out.println();
    }
}
