public class QueueWithLinkedList {

    // Node class
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Pointers to start and end of the queue
    Node start, end;

    // Constructor
    public QueueWithLinkedList() {
        start = end = null;
    }

    // enqueue(x)
    public void enqueue(int x) {
        Node newNode = new Node(x);

        if (isEmpty()) {
            start = end = newNode;
        } else {
            end.next = newNode;
            end = newNode;
        }
        System.out.println(x + " enqueued.");
    }

    // dequeue()
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow! Cannot dequeue.");
            return -1;
        }
        int val = start.data;
        start = start.next;

        if (start == null) {
            end = null; // Queue is now empty
        }

        return val;
    }

    // peek()
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }
        return start.data;
    }

    // isEmpty()
    public boolean isEmpty() {
        return start == null;
    }

    // display()
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
        } else {
            System.out.print("Queue: ");
            Node temp = start;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }

    // Main method to test
    public static void main(String[] args) {
        QueueWithLinkedList queue = new QueueWithLinkedList();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        queue.display();

        System.out.println("Front element: " + queue.peek());

        System.out.println("Dequeued: " + queue.dequeue());
        queue.display();
    }
}
