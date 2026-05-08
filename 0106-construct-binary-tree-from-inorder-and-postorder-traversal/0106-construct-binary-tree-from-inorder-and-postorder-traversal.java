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
    int postidx = 0, n = 0;
    int[] inorder, postorder;
    Map<Integer,Integer> inordmap;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        this.n = inorder.length;
        this.postidx = n-1;
        this.inorder = inorder;
        this.postorder = postorder;

        inordmap = new HashMap<>();
        for(int i = 0; i < n; i++){
            inordmap.put(inorder[i], i);
        }
        return helper(0, n-1);
    }
    private TreeNode helper(int lo, int hi){
        if (lo > hi) return null;
        int rootval = postorder[postidx];
        TreeNode root = new TreeNode(rootval);
        postidx -= 1;
        int inordidx = inordmap.get(rootval);
        root.right = helper(inordidx + 1, hi);
        root.left = helper(lo, inordidx - 1);
        return root;

    }
}