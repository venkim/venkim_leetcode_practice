class Solution {
    int[][] grid;
    int m, n;
    public int maxPathScore(int[][] grid, int k) {
        this.grid = grid;
        this.m = grid.length;
        this.n = grid[0].length;

        // state depends on three things two grid x, y coords and cost remaining to spend
        Integer[][][] dp = new Integer[m][n][k+1];
        int rslt = helper(0, 0, k, dp);
        return (rslt < 0) ? -1 : rslt;
    }
    private int helper(int u, int v, int costremain, Integer[][][] dp){
        if (u >= m || v >= n){
            return Integer.MIN_VALUE;
        }
        int cost = (grid[u][v] >= 1) ? 1 : 0;
        if (cost > costremain) return Integer.MIN_VALUE;
        
        if (u == m-1 && v == n-1)
            return grid[u][v];
        if (dp[u][v][costremain] != null)
            return dp[u][v][costremain];
        
        int rslt = 0;
        int rgtx = helper(u+1, v, costremain - cost, dp);
        int down = helper(u, v+1, costremain - cost, dp);
        int best = Math.max(rgtx, down);
        if (best == Integer.MIN_VALUE){
            dp[u][v][costremain] = Integer.MIN_VALUE;
            return dp[u][v][costremain];
        }
        rslt = grid[u][v] + best;
        dp[u][v][costremain] = rslt;
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna