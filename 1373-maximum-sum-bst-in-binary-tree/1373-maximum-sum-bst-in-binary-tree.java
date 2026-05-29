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
    public int maxSumBST(TreeNode root) {
        this.maxsum = 0;
        helper(root);
        return maxsum;
    }
    private int[] helper(TreeNode curr){
        if (curr == null){
            // [minval, maxval, sumsofar] - for null node special case to satisfy constraints
            return new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE, 0};
        }
        int[] lft = helper(curr.left);
        int[] rgt = helper(curr.right);

        if (lft[1] < curr.val && curr.val < rgt[0]){
            // valid BST if we came here
            int cursum = lft[2] + rgt[2] + curr.val;
            maxsum = Math.max(maxsum, cursum);

            int minval = Math.min(curr.val, lft[0]);
            int maxval = Math.max(curr.val, rgt[1]);

            return new int[]{minval, maxval, cursum};
        }
        // invalid BST
        return new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE, 0};
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna