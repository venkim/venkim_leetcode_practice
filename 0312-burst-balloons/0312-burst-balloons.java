class Solution {
    public int maxCoins(int[] nums) {
        int[] a = new int[nums.length + 2];
        a[0] = 1;
        for(int i = 0; i < nums.length; i++){
            a[i+1] = nums[i];
        }
        a[a.length - 1] = 1;
        int n = a.length;
        Integer[][] dp = new Integer[n][n];
        return helper(1, n-2, a, dp);
    }
    private int helper(int lft, int rgt, int[] a, Integer[][] dp){
        if (lft > rgt) return 0;
        if (dp[lft][rgt] != null) return dp[lft][rgt];
        int rslt = 0;
        for(int i = lft; i <= rgt; i++){
            int lftBurst = helper(lft, i-1, a, dp);
            int rgtBurst = helper(i+1, rgt, a, dp);
            int curBurst = a[lft-1] * a[i] * a[rgt + 1];
             
            rslt = Math.max(rslt, lftBurst + rgtBurst + curBurst);
        }
        dp[lft][rgt] = rslt;
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna