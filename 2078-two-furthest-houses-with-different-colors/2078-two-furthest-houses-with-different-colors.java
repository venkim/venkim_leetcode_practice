class Solution {
    // int rslt = 0;
    int[] colors;
    public int maxDistance(int[] colors) {
        int n = colors.length;
        this.colors = colors;
        int lo = 0, hi = n - 1;
        Integer[][] dp = new Integer[n][n];
        return helper(lo, hi, dp);
    }
    private int helper(int u, int v, Integer[][] dp){
        if (u > v) return 0;
        if (dp[u][v] != null) return dp[u][v];
        int res = 0;
        if (colors[u] != colors[v]){
            res = Math.abs(u - v);
            dp[u][v] = res;
            return dp[u][v];
        }

        res = Math.max( helper(u+1, v, dp), helper(u, v-1, dp));
        dp[u][v] = res;
        return dp[u][v];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna