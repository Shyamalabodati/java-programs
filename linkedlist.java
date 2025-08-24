public class linkedlist {
    
    class node { 
        int value;
        node next;

        node(int value) {
            this.value = value;
            this.next = null;
        }
    }

    node head = null;  // Declare head of the list

    public void insert(int value) {
        node newnode = new node(value);
        if (head == null) {
            head = newnode;
        } else {
            node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newnode;
        }
    }

    public void display() {
        node temp = head;
        while (temp != null) {
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        linkedlist list = new linkedlist();
        list.insert(2);
        list.insert(20);
        list.insert(25);
        list.insert(29);

        list.display();  // Expected: 2 -> 20 -> 25 -> 29 -> null
    }
}
