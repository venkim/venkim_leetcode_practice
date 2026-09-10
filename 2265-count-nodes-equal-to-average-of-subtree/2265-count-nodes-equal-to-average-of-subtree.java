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
    int rslt = 0;
    public int averageOfSubtree(TreeNode root) {
        helper(root);
        return rslt;
    }
    private int[] helper(TreeNode curr){
        if (curr == null){
            return new int[]{0,0};
        }
        int[] lft = helper(curr.left);
        int[] rgt = helper(curr.right);
        int totsum = lft[0] + rgt[0] + curr.val;
        int totcount = lft[1] + rgt[1] + 1;
        if (totsum / totcount == curr.val)
            rslt += 1;
        return new int[]{totsum, totcount};
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna