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
    enum CAM_STATUS {
        HAS_CAMERA, COVERED, UNCOVERED
    }
    int count;
    public int minCameraCover(TreeNode root) {
        this.count = 0;
        if (root == null) return count;
        CAM_STATUS rootstat = helper(root);
        if (rootstat == CAM_STATUS.UNCOVERED){
            return 1 + count;
        }
        return count;
    }
    private CAM_STATUS helper(TreeNode curr){
        if (curr == null){
            return CAM_STATUS.COVERED;
        }
        CAM_STATUS lft = helper(curr.left);
        CAM_STATUS rgt = helper(curr.right);
        if (lft == CAM_STATUS.COVERED && rgt == CAM_STATUS.COVERED){
            return CAM_STATUS.UNCOVERED;
        }
        if (lft == CAM_STATUS.UNCOVERED || rgt == CAM_STATUS.UNCOVERED){
            count += 1;
            return CAM_STATUS.HAS_CAMERA;
        }
        if (lft == CAM_STATUS.HAS_CAMERA || rgt == CAM_STATUS.HAS_CAMERA){
            return CAM_STATUS.COVERED;
        }
        return CAM_STATUS.UNCOVERED;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna