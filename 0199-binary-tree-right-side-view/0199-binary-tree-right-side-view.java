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
        if (root == null) return new ArrayList<>();
        
        List<Integer> lst = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()){
            Queue<TreeNode> newt = new LinkedList<>();
            int sz = q.size();
            for(int i = 0; i < sz; i++){
                TreeNode curr = q.poll();
                if (i == sz - 1){
                    lst.add( curr.val );
                }
                if (curr.left != null){
                    newt.add(curr.left);
                }
                if (curr.right != null){
                    newt.add(curr.right);
                }
            }
            q = newt;
        }
        return lst;
    }
}