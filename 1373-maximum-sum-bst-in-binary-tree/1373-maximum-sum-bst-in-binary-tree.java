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
    int maxsum = 0;
    public int maxSumBST(TreeNode root) {
        helper(root);
        return maxsum;
    }
    private int[] helper(TreeNode node){
        if (node == null){
            // maxval, minval, sumBST, isBST
            return new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE, 0, 1};
        }
        int[] lft = helper(node.left);
        int[] rgt = helper(node.right);

        if (lft[3] == 1 && rgt[3] == 1 &&
            node.val > lft[1] && node.val < rgt[0]){
            int cursum = node.val + lft[2] + rgt[2];
            maxsum = Math.max(maxsum, cursum);

            int min = Math.min(node.val, lft[0]);
            int max = Math.max(node.val, rgt[1]);
            return new int[]{min, max, cursum, 1};
        } else {
            // invalid BST
            return new int[]{0, 0, 0, 0};
        }

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna