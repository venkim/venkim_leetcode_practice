class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] a = new int[2+n];
        a[0] = 1;
        for(int i = 0; i < n; i++){
            a[i+1] = nums[i];
        }
        a[1+n] = 1;
        Integer[][] dp = new Integer[2+n][2+n];
        return helper(a, 1, n, dp);
    }
    private int helper(int[] a, int lo, int hi, Integer[][] dp){
        if (lo > hi) return 0;
        if (dp[lo][hi] != null)
            return dp[lo][hi];
        int rslt = 0;
        for(int i = lo; i <= hi; i++){
            int lftBurst = helper(a, lo, i - 1, dp);
            int rgtBurst = helper(a, i + 1, hi, dp);
            int curBurst = a[lo-1] * a[i] * a[hi + 1];
            rslt = Math.max(rslt, lftBurst + curBurst + rgtBurst);
        }
        dp[lo][hi] = rslt;
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna