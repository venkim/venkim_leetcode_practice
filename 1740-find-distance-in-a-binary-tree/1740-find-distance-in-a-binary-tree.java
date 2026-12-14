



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
    TreeNode pnode, qnode;
    int p, q;
    public int findDistance(TreeNode root, int p, int q) {
        this.p = p;
        this.q = q;
        if (p == q) return 0;
        Map<TreeNode,TreeNode> parmap = new HashMap<>();
        popMap(root, parmap);
        Queue<TreeNode> nodeq = new LinkedList<>();
        nodeq.offer(pnode);
        int steps = 0;
        Set<TreeNode> seen = new HashSet<>();
        seen.add(pnode);
        while (!nodeq.isEmpty()){
            int sz = nodeq.size();
            while (sz-- > 0){
                TreeNode curr = nodeq.poll();
                if (curr == qnode) return steps;
                if (curr.left != null && seen.add(curr.left)){
                    nodeq.offer(curr.left);
                }
                if (curr.right != null && seen.add(curr.right)){
                    nodeq.offer(curr.right);
                }
                if (parmap.containsKey(curr)){
                    nodeq.offer(parmap.get(curr));
                }
            }
            steps++;
        }
        return -1;
    }
    private void popMap(TreeNode curr, Map<TreeNode,TreeNode> pmap){
        Queue<TreeNode> tq = new LinkedList<>();
        tq.offer(curr);
        while (!tq.isEmpty()){
            curr = tq.poll();
            if (curr.val == p){
                pnode = curr;
            } else if (curr.val == q){
                qnode = curr;
            }
            if (curr.left != null){
                pmap.put(curr.left, curr);
                tq.offer(curr.left);
            }
            if (curr.right != null){
                pmap.put(curr.right, curr);
                tq.offer(curr.right);
            }
        }
    }
}