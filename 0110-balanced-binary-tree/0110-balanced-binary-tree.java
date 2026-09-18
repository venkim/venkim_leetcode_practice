/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isBalanced(TreeNode root) {
        if (root == null) return true;
        int lftHgt = getHeight(root.left);
        int rgtHgt = getHeight(root.right);
        if (Math.abs(lftHgt - rgtHgt) > 1) return false;
        return isBalanced(root.left) && isBalanced(root.right);
    }
    private int getHeight(TreeNode curr){
        if (curr == null) return 0;
        if (curr.left == null && curr.right == null) return 1;
        int lftHgt = getHeight(curr.left);
        int rgtHgt = getHeight(curr.right);
        return Math.max(lftHgt, rgtHgt) + 1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna