import java.util.ArrayList;

class Stack<T> {
    private ArrayList<T> items = new ArrayList<>();

    public void push(T item) {
        items.add(item);
    }

    public T pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Cannot pop from an empty stack.");
            return null;
        }
        return items.remove(items.size() - 1);
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return null;
        }
        return items.get(items.size() - 1);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}

public class GenericStackDemo {
    public static void main(String[] args) {
        System.out.println("--- Integer Stack ---");
        Stack<Integer> intStack = new Stack<>();
        intStack.push(10);
        intStack.push(20);
        System.out.println("Top element (peek): " + intStack.peek());
        System.out.println("Popped: " + intStack.pop());
        System.out.println("Popped: " + intStack.pop());
        intStack.pop();

        System.out.println("\n--- String Stack ---");
        Stack<String> strStack = new Stack<>();
        strStack.push("Java");
        strStack.push("Python");
        System.out.println("Top element (peek): " + strStack.peek());
        System.out.println("Popped: " + strStack.pop());
    }
}
