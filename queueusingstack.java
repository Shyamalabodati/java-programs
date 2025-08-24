import java.util.Stack;

public class QueueUsingOneStack {
    Stack<Integer> stack = new Stack<>();

    // Enqueue is simple
    public void enqueue(int x) {
        stack.push(x);
        System.out.println(x + " enqueued.");
    }

    // Dequeue using recursion
    public int dequeue() {
        if (stack.isEmpty()) {
            System.out.println("Queue Underflow!");
            return -1;
        }

        // Base case: only one element means it's the front of the queue
        int x = stack.pop();
        if (stack.isEmpty()) {
            return x; // oldest element
        }

        // Recursively remove the bottom element
        int result = dequeue();

        // Push back all other elements after popping the front
        stack.push(x);

        return result;
    }

    // Display all elements (not in true queue order visually)
    public void display() {
        if (stack.isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        System.out.println("Queue (top is rear): " + stack);
    }

    // Main method to test
    public static void main(String[] args) {
        QueueUsingOneStack q = new QueueUsingOneStack();

        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.display();

        System.out.println("Dequeued: " + q.dequeue());
        q.display();
    }
}
