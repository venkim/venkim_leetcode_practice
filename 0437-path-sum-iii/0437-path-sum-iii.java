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
    Map<Long,Integer> frqmap;
    int targetSum, rslt, maxsum;
    public int pathSum(TreeNode root, int targetSum) {
        this.targetSum = targetSum;;
        this.rslt = 0;
        this.maxsum = 0;
        frqmap = new HashMap<>();
        frqmap.put(0l, 1);

        helper(root, 0l);
        return rslt;
    }
    private void helper(TreeNode curr, long sumsofar){
        if (curr == null){
            return;
        }
        sumsofar += curr.val;
        rslt += frqmap.getOrDefault(sumsofar - targetSum, 0);
        this.maxsum = Math.max(maxsum, rslt);

        frqmap.put(sumsofar, 1 + frqmap.getOrDefault(sumsofar, 0));

        helper(curr.left, sumsofar);
        helper(curr.right, sumsofar);

        frqmap.put(sumsofar, frqmap.get(sumsofar) - 1);
        sumsofar -= curr.val;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna