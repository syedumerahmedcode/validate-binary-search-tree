public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        /**
         * Given the root of a binary tree, determine if it is a valid binary search tree (BST).
        
        A valid BST is defined as follows:
        
        The left subtree of a node contains only nodes with keys strictly less than the node's key.
        The right subtree of a node contains only nodes with keys strictly greater than the node's key.
        Both the left and right subtrees must also be binary search trees.
        
        
        Example 1:
        
        
        Input: root = [2,1,3]
        Output: true
        Example 2:
        
        
        Input: root = [5,1,4,null,null,3,6]
        Output: false
        Explanation: The root node's value is 5 but its right child's value is 4.
         */
        Solution solution = new Solution();
        // Creating a valid binary search tree
        TreeNode root = new TreeNode(2);
        root.left = new TreeNode(1);
        root.right = new TreeNode(3);

        boolean isValid = solution.isValidBST(root);
        System.out.println("Is the binary tree constructed above valid: " + isValid);
        
        // Creating an invalid binary search tree
        TreeNode invalidRoot = new TreeNode(5);
        invalidRoot.left = new TreeNode(1);
        invalidRoot.right = new TreeNode(4);
        invalidRoot.right.left = new TreeNode(3);
        invalidRoot.right.right = new TreeNode(6);

        // Invoking the isValidBST method on the invalid tree
        boolean invalidResult = solution.isValidBST(invalidRoot);
        System.out.println("Is the binary tree constructed above valid: " + invalidResult);
    }
}
