/**
 * Exercise 01 Solution: Generic Stack.
 */
import java.util.*;

public class Exercise01Solution {

    public static void main(String[] args) {
        System.out.println("=== Generic Stack ===\n");

        Stack<String> stack = new Stack<>();
        stack.push("first");
        stack.push("second");
        System.out.println("pop: " + stack.pop());
        System.out.println("peek: " + stack.peek());
        Stack<Integer> intStack = new Stack<>();
        intStack.push(10);
        System.out.println("int pop: " + intStack.pop());
    }
}

class Stack<T> {
    private final List<T> list = new ArrayList<>();

    public void push(T item) {
        list.add(item);
    }

    public T pop() {
        if (list.isEmpty()) throw new IllegalStateException("Stack is empty");
        return list.remove(list.size() - 1);
    }

    public T peek() {
        if (list.isEmpty()) throw new IllegalStateException("Stack is empty");
        return list.get(list.size() - 1);
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }
}
