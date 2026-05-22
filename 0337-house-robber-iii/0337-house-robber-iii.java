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
        int[] curr = helper(root);
        return Math.max(curr[0], curr[1]);
    }
    // [steal this, dont steal this]
    private int[] helper(TreeNode curr){
        if (curr == null){
            return new int[]{0,0};
        }
        if (curr.left == null && curr.right == null){
            return new int[]{curr.val, 0};
        }
        int[] lft = helper(curr.left);
        int[] rgt = helper(curr.right);

        // to steal this - take dont steal of lft and rgt
        //    dont steal here but take the best of stolen lft,right
        //    or 
        int take = Math.max( curr.val + (lft[1] + rgt[1]) , 
                    lft[0] + rgt[0]);
        int notake = Math.max(lft[0], lft[1]) + Math.max(rgt[0],rgt[1]);
        return new int[]{take, notake};
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna