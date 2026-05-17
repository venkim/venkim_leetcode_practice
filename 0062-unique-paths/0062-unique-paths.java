class Solution {
    int m, n;
    private static final int[][] dirs = {
        {1,0},{0, 1}
    };
    public int uniquePaths(int m, int n) {
        this.m = m;
        this.n = n;
        Integer[][] dp = new Integer[m][n];
        return helper(0, 0, dp);
    }
    private int helper(int u, int v, Integer[][] dp){
        if (u == m-1 && v == n-1){
            return 1;
        }
        if (dp[u][v] != null){
            return dp[u][v];
        }
        int rslt = 0;
        for(int[] dir: dirs){
            int nx = u + dir[0];
            int ny = v + dir[1];
            if (!isValid(nx, ny))
                continue;
            rslt += helper(nx, ny, dp);
        }
        dp[u][v] = rslt;
        return dp[u][v];

    }
    private boolean isValid(int u, int v){
        if (u < 0 || u >= m || v < 0 || v >= n)
            return false;
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna