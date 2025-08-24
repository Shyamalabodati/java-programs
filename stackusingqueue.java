public import java.util.LinkedList;
import java.util.Queue;

public class StackUsingOneQueue {
    Queue<Integer> q = new LinkedList<>();

    // push(x)
    public void push(int x) {
        q.add(x);
        int size = q.size();
        for (int i = 1; i < size; i++) {
            q.add(q.remove()); // Rotate elements
        }
    }

    // pop()
    public int pop() {
        if (q.isEmpty()) {
            System.out.println("Stack Underflow!");
            return -1;
        }
        return q.remove();
    }

    // peek()
    public int peek() {
        if (q.isEmpty()) {
            System.out.println("Stack is empty.");
            return -1;
        }
        return q.peek();
    }

    // isEmpty()
    public boolean isEmpty() {
        return q.isEmpty();
    }

    // display()
    public void display() {
        System.out.println("Stack (top to bottom): " + q);
    }

    // Main method to test
    public static void main(String[] args) {
        StackUsingOneQueue stack = new StackUsingOneQueue();

        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.display();

        System.out.println("Top: " + stack.peek());
        System.out.println("Popped: " + stack.pop());
        stack.display();
    }
}
 {
    
}
