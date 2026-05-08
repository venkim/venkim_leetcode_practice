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
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> lst = new ArrayList<>();
        helper(0, root, lst);
        return lst;
    }
    private void helper(int lvl, TreeNode curr, List<Integer> lst){
        if (curr == null)
            return;
        if (lst.size() == lvl){
            lst.add(curr.val);
        }
        if (curr.right != null){
            helper(lvl+1, curr.right, lst);
        } 
        if (curr.left != null){
            helper(lvl + 1, curr.left, lst);
        }

    }
}