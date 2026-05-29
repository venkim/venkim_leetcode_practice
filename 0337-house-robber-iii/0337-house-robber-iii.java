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
    int maxsum;
    public int rob(TreeNode root) {
        this.maxsum = 0;
        int[] rslt = helper(root);
        return Math.max(rslt[0], rslt[1]);
    }
    // [ dont steal, steal]
    private int[] helper(TreeNode curr){
        if (curr == null){
            return new int[]{0, 0};
        }
        int[] lft = helper(curr.left);
        int[] rgt = helper(curr.right);

        int take = curr.val + lft[0] + rgt[0];
        // i.e., perhaps dont even take and use downstream takes
        take = Math.max(take, lft[1] + rgt[1]);
        int notake = lft[1] + rgt[1];
        return new int[]{notake, take};
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna