# Module 09: Collections Framework

## Table of Contents
- [Collections Hierarchy](#collections-hierarchy)
- [List Interface](#list-interface)
- [Set Interface](#set-interface)
- [Map Interface](#map-interface)
- [Queue Interface](#queue-interface)
- [Comparable vs Comparator](#comparable-vs-comparator)
- [Fail-Fast vs Fail-Safe](#fail-fast-vs-fail-safe)
- [Interview Quick Reference](#interview-quick-reference)

---

## Collections Hierarchy

```
                         Iterable<E>
                             │
                        Collection<E>
                             │
         ┌───────────────────┼───────────────────┐
         │                   │                   │
      List<E>             Set<E>            Queue<E>
         │                   │                   │
    ┌────┴────┐        ┌────┴────┐         ┌────┴────┐
    │         │        │         │         │         │
ArrayList  LinkedList HashSet TreeSet  PriorityQueue Deque
                         │
                    LinkedHashSet


                        Map<K,V>
                           │
              ┌────────────┼────────────┐
              │            │            │
          HashMap      TreeMap    LinkedHashMap
              │
         Hashtable
```

---

## List Interface

Ordered collection that allows duplicates.

### ArrayList
- Dynamic array
- Fast random access: O(1)
- Slow insertion/deletion in middle: O(n)

```java
List<String> list = new ArrayList<>();
list.add("Apple");
list.add("Banana");
list.add(1, "Orange");  // Insert at index
String fruit = list.get(0);  // O(1) access
list.remove("Banana");
```

### LinkedList
- Doubly-linked list
- Fast insertion/deletion: O(1)
- Slow random access: O(n)

```java
LinkedList<String> list = new LinkedList<>();
list.addFirst("First");
list.addLast("Last");
list.removeFirst();
```

### ArrayList vs LinkedList

| Operation | ArrayList | LinkedList |
|-----------|-----------|------------|
| get(index) | O(1) | O(n) |
| add(element) | O(1)* | O(1) |
| add(index, element) | O(n) | O(n)** |
| remove(index) | O(n) | O(n)** |
| Memory | Less | More (node overhead) |

*Amortized, may need resize
**O(1) if at head/tail

---

## Set Interface

Collection with no duplicates.

### HashSet
- Uses HashMap internally
- No ordering
- O(1) operations

```java
Set<String> set = new HashSet<>();
set.add("Apple");
set.add("Apple");  // Ignored - duplicate
System.out.println(set.size());  // 1
```

### LinkedHashSet
- Maintains insertion order
- Slightly slower than HashSet

### TreeSet
- Sorted order (natural or Comparator)
- O(log n) operations

```java
Set<Integer> treeSet = new TreeSet<>();
treeSet.add(5);
treeSet.add(2);
treeSet.add(8);
// Iteration: 2, 5, 8 (sorted)
```

---

## Map Interface

Key-value pairs. Keys are unique.

### HashMap
- Hash table implementation
- Allows null key and values
- Not synchronized
- O(1) average operations

```java
Map<String, Integer> map = new HashMap<>();
map.put("Alice", 25);
map.put("Bob", 30);
int age = map.get("Alice");  // 25
map.getOrDefault("Unknown", 0);  // 0
map.containsKey("Alice");  // true
map.keySet();  // Set of keys
map.values();  // Collection of values
map.entrySet();  // Set of entries
```

### LinkedHashMap
- Maintains insertion order
- Slightly slower than HashMap

### TreeMap
- Sorted by keys
- O(log n) operations

### Hashtable vs HashMap

| Feature | HashMap | Hashtable |
|---------|---------|-----------|
| Synchronized | No | Yes |
| Null keys/values | Yes | No |
| Performance | Faster | Slower |
| Legacy | No | Yes |

---

## Queue Interface

FIFO (First-In-First-Out) collection.

### PriorityQueue
- Elements ordered by priority
- Min-heap by default

```java
Queue<Integer> pq = new PriorityQueue<>();
pq.offer(5);
pq.offer(2);
pq.offer(8);
pq.poll();  // Returns 2 (smallest)

// Max-heap
Queue<Integer> maxPq = new PriorityQueue<>(Collections.reverseOrder());
```

### Deque (Double-ended Queue)
```java
Deque<String> deque = new ArrayDeque<>();
deque.addFirst("First");
deque.addLast("Last");
deque.peekFirst();
deque.pollLast();
```

---

## Comparable vs Comparator

### Comparable (Natural Ordering)
```java
public class Person implements Comparable<Person> {
    private String name;
    private int age;
    
    @Override
    public int compareTo(Person other) {
        return this.age - other.age;  // Sort by age
    }
}

List<Person> people = new ArrayList<>();
Collections.sort(people);  // Uses compareTo
```

### Comparator (Custom Ordering)
```java
// Separate comparator
Comparator<Person> byName = (p1, p2) -> p1.getName().compareTo(p2.getName());
Collections.sort(people, byName);

// Comparator factory methods
people.sort(Comparator.comparing(Person::getName));
people.sort(Comparator.comparing(Person::getAge).reversed());
people.sort(Comparator.comparing(Person::getName)
                      .thenComparing(Person::getAge));
```

| Comparable | Comparator |
|------------|------------|
| java.lang | java.util |
| compareTo(T o) | compare(T o1, T o2) |
| Single natural order | Multiple custom orders |
| Class must implement | Separate class/lambda |

---

## Fail-Fast vs Fail-Safe

### Fail-Fast
- Throws `ConcurrentModificationException` if modified during iteration
- ArrayList, HashMap, HashSet use fail-fast iterators

```java
List<String> list = new ArrayList<>();
list.add("A");
list.add("B");
for (String s : list) {
    list.remove(s);  // ConcurrentModificationException!
}
```

### Fail-Safe
- Works on a copy
- No exception but may not reflect latest changes
- CopyOnWriteArrayList, ConcurrentHashMap

```java
List<String> list = new CopyOnWriteArrayList<>();
list.add("A");
for (String s : list) {
    list.remove(s);  // OK - works on copy
}
```

---

## Interview Quick Reference

### When to Use What

| Need | Use |
|------|-----|
| Fast random access | ArrayList |
| Frequent insert/delete | LinkedList |
| No duplicates, unordered | HashSet |
| No duplicates, sorted | TreeSet |
| No duplicates, insertion order | LinkedHashSet |
| Key-value, fast lookup | HashMap |
| Key-value, sorted keys | TreeMap |
| Key-value, insertion order | LinkedHashMap |
| FIFO queue | LinkedList or ArrayDeque |
| Priority queue | PriorityQueue |

### Common Interview Questions

**Q1: How does HashMap work?**
- Uses array of buckets
- Hash code determines bucket
- Collision handled by linked list (or tree in Java 8+)

**Q2: HashMap internal structure (Java 8+)?**
- Array of Node (bucket)
- Linked list for collisions
- Tree (red-black) when list size > 8

**Q3: Initial capacity and load factor?**
- Default capacity: 16
- Default load factor: 0.75
- Resize when: size > capacity * loadFactor

**Q4: Why override both equals() and hashCode()?**
- HashMap uses hashCode() to find bucket
- Then equals() to find exact key
- If only equals() overridden, same logical keys may be in different buckets

---

## Next Steps

1. Run the examples in `examples/`
2. Take the quiz in `quiz.md`
3. Practice collection problems
4. Move to Module 10: Generics
