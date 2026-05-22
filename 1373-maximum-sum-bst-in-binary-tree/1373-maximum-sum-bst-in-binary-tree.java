class Solution {
    int maxSum = 0;

    public int maxSumBST(TreeNode root) {
        helper(root);
        return maxSum;
    }

    // returns int[] { min, max, sum, isBST }
    // isBST: 1 = valid BST, 0 = not
    private int[] helper(TreeNode node) {
        if (node == null)
            return new int[]{ Integer.MAX_VALUE, Integer.MIN_VALUE, 0, 1 };

        int[] left  = helper(node.left);
        int[] right = helper(node.right);

        // BST condition: both subtrees are BSTs,
        // node > max of left subtree, node < min of right subtree
        if (left[3] == 1 && right[3] == 1
                && node.val > left[1]    // greater than left's max
                && node.val < right[0])  // less than right's min
        {
            int sum = node.val + left[2] + right[2];
            maxSum = Math.max(maxSum, sum);

            int min = Math.min(node.val, left[0]);
            int max = Math.max(node.val, right[1]);
            return new int[]{ min, max, sum, 1 };
        }

        return new int[]{ 0, 0, 0, 0 }; // invalid BST — bounds don't matter anymore
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna