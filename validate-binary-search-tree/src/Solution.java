public class Solution {

    /**
     * A global variable to keep track of the value of previously visited node
     */
    private Integer prev;

    public boolean isValidBST(TreeNode root) {
        prev = null;
        return inOrder(root);
    }
    
    private boolean inOrder(TreeNode root) {
        /**
         * Base condition
         */
        if (root == null) {
            return true;
        }
        /**
         * recursion section
         */
        if (!inOrder(root.left)) {
            return false;
        }
        if (prev != null && root.val <= prev) {
            return false;
        }
        prev = root.val;
        return inOrder(root.right);
    }
}
