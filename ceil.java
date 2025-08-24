public int findCeil(Node root, int key) {
    int ceil = -1; // Initialize ceil as -1 (not found)

    while (root != null) {
        if (key == root.data) {
            // If exact match, that's the ceil
            return root.data;
        } 
        else if (key < root.data) {
            // If key is smaller, current node might be the ceil
            ceil = root.data;
            root = root.left; // try to find a smaller value on the left
        } 
        else {
            // If key is greater, ignore current node and go right
            root = root.right;
        }
    }

    return ceil;
}
