public class maximumDepthofBinaryTree {

    // Definition for a binary tree node
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // Function to find maximum depth
    public static int maxDepth(TreeNode root) {

        // Base case
        if (root == null) {
            return 0;
        }

        // Find depth of left and right subtree
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);

        // Return maximum depth
        return Math.max(leftDepth, rightDepth) + 1;
    }

    public static void main(String[] args) {

        /*
               3
             /   \
            9     20
                 /  \
               15    7
        */

        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        System.out.println("Maximum Depth: " + maxDepth(root));
    }
}