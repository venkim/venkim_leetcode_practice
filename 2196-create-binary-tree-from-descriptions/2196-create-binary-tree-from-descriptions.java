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
    // [parent, child, {isLeft true or false}]
    public TreeNode createBinaryTree(int[][] descriptions) {
        Set<Integer> nodechildren = new HashSet<>();
        for(int[] desc: descriptions){
            int child = desc[1];
            nodechildren.add( child );
        }
        int rootval = -1;
        TreeNode root = null;
        Map<Integer,TreeNode> parmap = new HashMap<>();
        for(int[] desc: descriptions){
            int parval = desc[0];
            int chdval = desc[1];
            if (!nodechildren.contains(parval)){
                rootval = parval;
            }

            TreeNode parnode = parmap.getOrDefault(parval, new TreeNode(parval));
            TreeNode chdnode = parmap.getOrDefault(chdval, new TreeNode(chdval));
            if (!parmap.containsKey(parval)){
                parmap.put(parval, parnode);
            }
            if (!parmap.containsKey(chdval)){
                parmap.put(chdval, chdnode);
            }
            if (desc[2] == 1){
                parnode.left = chdnode;
            } else {
                parnode.right = chdnode;
            }
        }
        return parmap.get(rootval);
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna