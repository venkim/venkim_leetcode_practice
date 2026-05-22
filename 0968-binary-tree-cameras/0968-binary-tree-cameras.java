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
    enum CAM_STAT  {
        UNCOVERED, COVERED, HAS_CAMERA
    };
    private int count;
    public int minCameraCover(TreeNode root) {
        this.count = 0;
        CAM_STAT stat = helper(root);
        if (stat.equals(CAM_STAT.UNCOVERED)){
            return 1 + count;
        }
        return count;  
    }
    private CAM_STAT helper(TreeNode curr){
        if (curr == null) return CAM_STAT.COVERED;
        CAM_STAT lft = helper(curr.left);
        CAM_STAT rgt = helper(curr.right);
        // if both lft and rgt are covered, return uncovered for this
        if (lft == CAM_STAT.COVERED && rgt == CAM_STAT.COVERED){
            return CAM_STAT.UNCOVERED;
        }
        // if lft or rgt is uncovered - we need a camera here
        if (lft == CAM_STAT.UNCOVERED || rgt == CAM_STAT.UNCOVERED){
            count += 1;
            return CAM_STAT.HAS_CAMERA;
        }
        // if lft or rgt has a camera - this node is covered.
        if (lft == CAM_STAT.HAS_CAMERA || rgt == CAM_STAT.HAS_CAMERA){
            return CAM_STAT.COVERED;
        }
        // any other condition - we are uncovered.
        return CAM_STAT.UNCOVERED;
    }

}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna