 public void deleteByValue(int value) {
    if (head == null) {
        System.out.println("List is empty.");
        return;
    }

    // If head itself needs to be deleted
    if (head.value == value) {
        head = head.next;
        return;
    }

    Node temp = head;
    while (temp.next != null && temp.next.value != value) {
        temp = temp.next;
    }

    // If the value is not found
    if (temp.next == null) {
        System.out.println("Value " + value + " not found in the list.");
    } else {
        // Bypass the node to delete
        temp.next = temp.next.next;
    }
}
 {
    
}
