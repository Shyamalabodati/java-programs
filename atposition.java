 public class LinkedList {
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

    // Delete node at given position
    public void deleteAtPosition(int position) {
        // Case 1: If list is empty
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        // Case 2: If the position is 0, delete the head node
        if (position == 0) {
            head = head.next;
            return;
        }

        // Case 3: Traverse to the node just before the one we want to delete
        Node temp = head;
        for (int i = 0; temp != null && i < position - 1; i++) {
            temp = temp.next;
        }

        // Case 4: If position is out of bounds
        if (temp == null || temp.next == null) {
            System.out.println("Position is out of range.");
            return;
        }

        // Case 5: Delete the node at the given position
        temp.next = temp.next.next;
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
        list.insert(50);

        System.out.println("Original list:");
        list.display();

        list.deleteAtPosition(3); // Deletes node at position 3 (which is 30)
        System.out.println("After deleting node at position 3:");
        list.display();

        list.deleteAtPosition(0); // Deletes the head node (which is 10)
        System.out.println("After deleting node at position 0:");
        list.display();
    }
}
 {
    
}
