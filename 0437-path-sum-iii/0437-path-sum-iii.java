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
    Map<Long, Integer> frqmap;
    int rslt, targetSum;
    public int pathSum(TreeNode root, int targetSum) {
        if (root == null) return 0;
        this.rslt = 0;
        this.targetSum = targetSum;
        frqmap = new HashMap<>();
        frqmap.put(0l, 1);
        helper(root, 0*1l);
        return rslt;
    }
    private void helper(TreeNode curr, long sumsofar){
        if (curr == null) return;
        sumsofar += curr.val;

        rslt += frqmap.getOrDefault(sumsofar - targetSum, 0);
        
        frqmap.put(sumsofar, 1 + frqmap.getOrDefault(sumsofar, 0));
        helper(curr.left, sumsofar);
        helper(curr.right, sumsofar);
        frqmap.put(sumsofar, frqmap.get(sumsofar) - 1);

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna