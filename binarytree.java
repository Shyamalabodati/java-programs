public import java.util.*;

public class BinaryTree {
    
    // Level Order traversal method
    public void levelOrderTraversal(TreeNode root) {
        if (root == null) return;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            System.out.print(node.val + " ");

            if (node.left != null) queue.add(node.left);
            if (node.right != null) queue.add(node.right);
        }
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        BinaryTree tree = new BinaryTree();
        System.out.print("Level Order Traversal: ");
        tree.levelOrderTraversal(root); // Output: 1 2 3 4 5
    }
}
 {
import java.util.LinkedList;

import javax.swing.tree.TreeNode;
    
}
