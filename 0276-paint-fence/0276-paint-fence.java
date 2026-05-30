class Solution {
    int n, k;
    public int numWays(int n, int k) {
        if (n == 1) return k;
        this.n = n;
        this.k = k;
        Integer[] dp = new Integer[n+1];
        return helper(n, k, dp);
    }
    private int helper(int i, int k, Integer[] dp){
        if (i == 1) return k;
        if (i == 2) return k*k;
        if (dp[i] != null) return dp[i];
        dp[i] =  (k-1) * ( helper(i-1, k, dp) + helper(i-2, k, dp) );
        return dp[i];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna