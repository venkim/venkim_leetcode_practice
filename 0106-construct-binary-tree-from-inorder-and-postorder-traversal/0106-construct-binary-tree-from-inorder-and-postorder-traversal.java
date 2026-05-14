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
    int[] inorder , postorder;
    int posidx = 0;
    Map<Integer,Integer> inposmap;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        this.inorder = inorder;
        this.postorder = postorder;
        
        int n = inorder.length;
        this.posidx = n-1;
        this.inposmap = new HashMap<>();
        for(int i = 0; i < inorder.length; i++){
            inposmap.put(inorder[i], i);
        }
        return helper(0, n-1);
    }
    private TreeNode helper(int lo, int hi){
        if (lo > hi) return null;
        TreeNode root = new TreeNode(postorder[posidx--]);

        int indxpos = inposmap.get(root.val);
        root.right = helper(indxpos + 1, hi);
        root.left = helper(lo, indxpos - 1);
        return root;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna