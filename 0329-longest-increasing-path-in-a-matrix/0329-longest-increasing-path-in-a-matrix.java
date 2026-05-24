class Solution {
    int[][] mat;
    int m, n;
    private static final int[][] dirs = {
        {0,1},{1,0},{0,-1},{-1,0}
    };
    int maxlen;
    public int longestIncreasingPath(int[][] mat) {
        this.mat = mat;
        this.m = mat.length;
        this.n = mat[0].length;
        this.maxlen = 1;

        // hold the longest length that can be reasched from this position
        Integer[][] dp = new Integer[m][n];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                helper(i, j, dp);
            }
        }
        return maxlen;
    }
    private int helper(int i, int j, Integer[][] dp){
        if (!isValid(i,j)) return 0;
        if (dp[i][j] != null) return dp[i][j];
        int rslt = 1;
        for(int[] dir: dirs){
            int nx = i + dir[0];
            int ny = j + dir[1];
            if (!isValid(nx, ny)) 
                continue;
            if (mat[nx][ny] <= mat[i][j])
                continue;
            rslt = Math.max(rslt, 1 + helper(nx, ny, dp));
        }
        maxlen = Math.max(maxlen, rslt);
        dp[i][j] = rslt;
        return rslt;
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