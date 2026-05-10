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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> rslt = new ArrayList<>();

        List<Integer> curr = new ArrayList<>();
        helper(root, 0, targetSum, curr, rslt);
        return rslt;
    }
    private void helper(TreeNode curr, int sumsofar, int targetSum, List<Integer> currlst, List<List<Integer>> rslt){
        if (curr == null) return;
        if (curr.left == null && curr.right == null){
            if (sumsofar + curr.val == targetSum){
                currlst.add(curr.val);
                rslt.add( new ArrayList<>(currlst) );
                currlst.remove(currlst.size() - 1);
                return;
            } else {
                return;
            }
        }

        if (curr.left != null){
            sumsofar += curr.val;
            currlst.add(curr.val);
            helper(curr.left, sumsofar, targetSum, currlst, rslt);
            currlst.remove(currlst.size() - 1);
            sumsofar -= curr.val;
        }

        if (curr.right != null){
            sumsofar += curr.val;
            currlst.add(curr.val);
            helper(curr.right, sumsofar, targetSum, currlst, rslt);
            currlst.remove(currlst.size() - 1);
            sumsofar -= curr.val;
        }
    }
}