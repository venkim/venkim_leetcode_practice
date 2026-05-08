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
    int[] preorder, inorder;
    int n, preidx;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        this.preorder = preorder;
        this.inorder = inorder;
        this.n = preorder.length;
        Map<Integer,Integer> inordermap = new HashMap<>();
        for(int i = 0; i < n; i++){
            inordermap.put(inorder[i], i);
        }
        preidx = 0;
        return helper(0, n-1, inordermap);
    }
    private TreeNode helper(int lo, int hi, Map<Integer,Integer> inordermap){
        if (lo > hi) return null;
        
        int rootval = preorder[preidx++];
        TreeNode root = new TreeNode(rootval);
        int inidx = inordermap.get(rootval);
        root.left = helper(lo, inidx - 1, inordermap);
        root.right = helper(inidx + 1, hi, inordermap);
        return root;
    }
}