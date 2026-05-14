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
    int preidx = 0;
    int[] preorder, inorder;
    Map<Integer,Integer> inordmap;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = preorder.length;
        this.preidx = 0;
        this.preorder = preorder;
        this.inorder = inorder;
        inordmap = new HashMap<>();
        for(int i = 0; i < n; i++){
            inordmap.put(inorder[i], i);
        }
        return preinTree(0, n-1);
    }
    private TreeNode preinTree(int lo, int hi){
        if (lo > hi){
            return null;
        }
        TreeNode root = new TreeNode(preorder[preidx++]);
        int inpos = inordmap.get(root.val);
        root.left = preinTree(lo, inpos - 1);
        root.right = preinTree(inpos + 1, hi);
        return root;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna