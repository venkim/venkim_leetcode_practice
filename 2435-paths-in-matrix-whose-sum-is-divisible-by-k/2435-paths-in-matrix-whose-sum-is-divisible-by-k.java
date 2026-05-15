class Solution {
    int[][] grid;
    int m, n;
    int k;
    private static final int MOD = (int)(1e9 + 7);
    public int numberOfPaths(int[][] grid, int k) {
        this.grid = grid;
        this.m = grid.length;
        this.n = grid[0].length;
        this.k = k;

        Integer[][][] dp = new Integer[m+1][n+1][k];

        return helper(1, 1, 0, dp);
    }
    // state is determined by row, col, sum % k
    private int helper(int u, int v, int sumsofar, Integer[][][] dp){
        if (!isValid(u, v)) return 0;

        sumsofar = (sumsofar + grid[u-1][v-1]) % k;
        // base case
        if (u == m && v == n){
            if (sumsofar == 0) 
                return 1;
            return 0;
        }
        if (dp[u][v][sumsofar] != null)
            return dp[u][v][sumsofar];
        
        dp[u][v][sumsofar] = (helper(u+1,v,sumsofar, dp) + helper(u,v+1,sumsofar,dp)) % MOD;
        return dp[u][v][sumsofar];
    }
    private boolean isValid(int u, int v){
        if (u > m || v > n) return false;
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna