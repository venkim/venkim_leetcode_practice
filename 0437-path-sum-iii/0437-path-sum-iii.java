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
    Map<Long,Integer> summap;
    int targetSum, rslt;
    public int pathSum(TreeNode root, int targetSum) {
       if (root == null) return 0;
       this.rslt = 0;
       this.targetSum = targetSum;
       summap = new HashMap<>();
       summap.put(0l, 1);
       helper(root, 0l);
       return rslt;
    }
    private void helper(TreeNode curr, long sumsofar){
       if (curr == null) return;
       sumsofar += curr.val;

       rslt += summap.getOrDefault(sumsofar - targetSum, 0);
       summap.put(sumsofar, 1 + summap.getOrDefault(sumsofar, 0));
       helper(curr.left, sumsofar);
       helper(curr.right, sumsofar);
       summap.put(sumsofar, summap.get(sumsofar) - 1);
       sumsofar -= curr.val;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna