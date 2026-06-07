class Solution {
    
    public int maxCoins(int[] nums) {
        // burst balloons - score is a[i-1] * a[i] * a[i+1]
        // can we add two pretend balloons - 1 and 1 on either side.
        int len = nums.length;
        int n = 2 + len;
        int[] a = new int[n];
        a[0] = 1;
        a[len+1] = 1;
        for(int i = 0; i < len; i++){
            a[i+1] = nums[i];
        }
       
        Integer[][] dp = new Integer[n][n];
        return helper(a, 1, n-2, dp);
    }
    private int helper(int[] a,int lo, int hi, Integer[][] dp){
        if (lo > hi) return 0;
  
        if (dp[lo][hi] != null)
            return dp[lo][hi];
        int rslt = Integer.MIN_VALUE;
        for(int i = lo; i <= hi; i++){
            int lftBurst = helper(a, lo, i - 1, dp);
            int rgtBurst = helper(a, i + 1, hi, dp);
            int curBurst = a[lo - 1] * a[i] * a[hi + 1];
            rslt = Math.max(rslt, lftBurst + curBurst + rgtBurst);
        }
        dp[lo][hi] = rslt;
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna