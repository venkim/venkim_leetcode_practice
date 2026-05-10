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
    public int sumOfLeftLeaves(TreeNode root) {
        int sum = 0;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()){
            TreeNode curr = q.poll();
            if (curr.left != null){
                if (isLeaf(curr.left)){
                    sum += curr.left.val;
                }
                q.offer(curr.left);
            }
            if (curr.right != null){
                q.offer(curr.right);
            }
        }
        return sum;
    }
    private boolean isLeaf(TreeNode curr){
        if (curr.left == null && curr.right == null){
            return true;
        }
        return false;
    }
}