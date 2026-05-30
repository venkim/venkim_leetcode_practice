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
    int maxbstsum = 0;
    public int maxSumBST(TreeNode root) {
        this.maxbstsum = 0;
        helper(root);
        return maxbstsum;
    }
    private int[] helper(TreeNode curr){
        if (curr == null){
            // return [minvalue, maxvalue, sum]
            return new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE, 0};
        }
        int[] lft = helper(curr.left);
        int[] rgt = helper(curr.right);

        // maximum value from left < node.val < min value from right side
        if (lft[1] < curr.val && curr.val < rgt[0]){
            int sum = curr.val + lft[2] + rgt[2];
            maxbstsum = Math.max(sum, maxbstsum);
            int minval = Math.min(curr.val, lft[0]);
            int maxval = Math.max(curr.val, rgt[1]);
            return new int[]{minval, maxval, sum};
        }
        // return an invalid entry
        return new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, 0};

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna