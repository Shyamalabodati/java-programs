// Definition for a binary tree node
class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    
    TreeNode(int val) {
        this.val = val;
    }
}

public class BinaryTreeDepth {
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0; // base case: if the tree is empty
        }
        
        int leftDepth = maxDepth(root.left);   // recursively find depth of left subtree
        int rightDepth = maxDepth(root.right); // recursively find depth of right subtree
        
        return Math.max(leftDepth, rightDepth) + 1; // add 1 for the current node
    }
    
    public static void main(String[] args) {
        // Example Tree:
        //       1
        //      / \
        //     2   3
        //    /
        //   4
        
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        
        BinaryTreeDepth tree = new BinaryTreeDepth();
        System.out.println("Maximum depth of the tree: " + tree.maxDepth(root)); // Output: 3
    }
}
