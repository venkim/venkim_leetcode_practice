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
    int tsum;
    boolean rslt;
    public boolean hasPathSum(TreeNode root, int targetSum) {
        this.tsum = targetSum;
        if (root == null && targetSum != 0)
            return false;
        rslt = false;
        helper(root, 0);
        return rslt;
    }
    private void helper(TreeNode curr, int sum){
        if (curr == null)
            return;
        sum += curr.val;
        if (curr.left == null && curr.right == null &&
            sum == tsum){
            rslt = true;
        }
        helper(curr.left, sum);
        helper(curr.right, sum);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna