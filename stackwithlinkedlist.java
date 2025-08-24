 public class StackWithLinkedList {
    
    // Node class for linked list
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Top of the stack
    Node top;

    // Constructor
    StackWithLinkedList() {
        this.top = null;
    }

    // push(x)
    public void push(int x) {
        Node newNode = new Node(x);
        newNode.next = top;
        top = newNode;
        System.out.println(x + " pushed to stack.");
    }

    // pop()
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Cannot pop.");
            return -1;
        }
        int val = top.data;
        top = top.next;
        return val;
    }

    // peek()
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return -1;
        }
        return top.data;
    }

    // isEmpty()
    public boolean isEmpty() {
        return top == null;
    }

    // display()
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }
        System.out.print("Stack: ");
        Node temp = top;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Main method to test
    public static void main(String[] args) {
        StackWithLinkedList stack = new StackWithLinkedList();

        stack.push(100);
        stack.push(200);
        stack.push(300);

        stack.display();

        System.out.println("Top element: " + stack.peek());

        System.out.println("Popped: " + stack.pop());

        stack.display();
    }
}
 {
    
}
