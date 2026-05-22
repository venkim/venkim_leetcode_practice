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
    public int rob(TreeNode root) {
        int[] rslt = helper(root);
        return Math.max(rslt[0], rslt[1]);
    }
    // [steal this, dont steal]
    private int[] helper(TreeNode curr){
        if (curr == null) return new int[]{0, 0};
        int[] lft = helper(curr.left);
        int[] rgt = helper(curr.right);
        int take = curr.val + (lft[1] + rgt[1]);
        take = Math.max(take, (lft[0] + rgt[0]));
       

        int notake = (lft[0] + rgt[0]); // just take childrens best
        notake = Math.max(notake, lft[1] + rgt[1]);
        return new int[]{take, notake};
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna