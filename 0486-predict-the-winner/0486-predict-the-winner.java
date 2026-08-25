class Solution {
    // let maxDiff(lft, rgt) be a method that tries both approaches
    // then take lft and let the opponent take (lft+1, rgt)
    //   or take rgt and let the opponent take (lft, rgt - 1)
    //   the better of the two is what you want.
    //  what is th end condition - base lft == rgt - then take either
    public boolean predictTheWinner(int[] nums) {
        int n = nums.length;
        return (maxdiff(nums, 0, n-1) >= 0);
    }
    private int maxdiff(int[] nums, int lft, int rgt){
        if (lft == rgt){
            return nums[lft];
        }
        int lftDiff = nums[lft] - maxdiff(nums, lft + 1, rgt);
        int rgtDiff = nums[rgt] - maxdiff(nums, lft, rgt - 1);
        return Math.max(lftDiff, rgtDiff);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna