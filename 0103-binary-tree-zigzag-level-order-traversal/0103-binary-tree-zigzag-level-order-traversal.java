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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        int lvl = 1;
        List<List<Integer>> rslt = new ArrayList<>();
        if (root == null) return rslt;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer( root );
        while (!q.isEmpty()){
            List<Integer> t = new ArrayList<>();
            int sz = q.size();
            for(int i = 0; i < sz; i++){
                TreeNode curr = q.poll();
                if (lvl % 2 == 1){
                    t.add(curr.val);
                } else {
                    t.add(0, curr.val);
                }
                if (curr.left != null){
                    q.offer(curr.left);
                }
                if (curr.right != null){
                    q.offer(curr.right);
                }
            }
            lvl += 1;
            rslt.add( t );
        }
        return rslt;
    }
}