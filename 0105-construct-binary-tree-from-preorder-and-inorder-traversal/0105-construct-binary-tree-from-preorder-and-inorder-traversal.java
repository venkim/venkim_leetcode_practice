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
    int[] inorder;
    int[] preorder;
    int n, preidx;
    Map<Integer,Integer> inposmap;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        this.n = preorder.length;
        this.preidx = 0;
        this.inorder = inorder;
        this.preorder = preorder;
        inposmap = new HashMap<>();
        for(int i = 0; i < n; i++){
            inposmap.put(inorder[i], i);
        }
        return helper(0, n-1);
    }
    private TreeNode helper(int lo, int hi){
        if (lo > hi) return null;
        // root will be the preorder 0
        int rootval = preorder[preidx++];
        TreeNode root = new TreeNode(rootval);

        // find the index of the rootval in 
        int rootidx = inposmap.get(rootval);
        root.left = helper(lo, rootidx - 1);
        root.right = helper(rootidx + 1, hi);
        return root;
    }
}