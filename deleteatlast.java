public public class LinkedList {
    class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
            this.next = null;
        }
    }

    Node head = null;

    // Insert node at end
    public void insert(int value) {
        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
    }

    // Delete last node
    public void deleteLast() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        // Only one node
        if (head.next == null) {
            head = null;
            return;
        }

        // More than one node
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null; // Remove the last node
    }

    // Display the list
    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Test the linked list
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);

        System.out.println("Original list:");
        list.display();

        list.deleteLast();  // should delete 40
        System.out.println("After deleting last:");
        list.display();
    }
}
 {
    
}
