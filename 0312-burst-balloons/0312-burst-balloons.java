class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] a = new int[2 + n];
        n = a.length;
        a[0] = 1;
        for(int i = 0; i < n - 2; i++){
            a[i+1] = nums[i];
        }
        a[n-1] = 1;
        Integer[][] dp = new Integer[n][n];
        return helper(a, 1, n-2, dp);
    }
    private int helper(int[] a, int lft, int rgt, Integer[][] dp){
        if (lft > rgt) return 0;
        if (dp[lft][rgt] != null) return dp[lft][rgt];
        int rslt = 0;
        for(int i = lft; i <= rgt; i++){
            int lftBurst = helper(a, lft, i - 1, dp);
            int rgtBurst = helper(a, i + 1, rgt, dp);
            int currval = a[lft-1] * a[i] * a[rgt+1];
            rslt = Math.max(rslt, lftBurst + rgtBurst + currval);
        }
        dp[lft][rgt] = rslt;
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna