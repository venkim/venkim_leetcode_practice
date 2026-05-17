class Solution {
    int[][] mat;
    int m, n;
    public int minFallingPathSum(int[][] mat) {
        this.mat = mat;
        this.m = mat.length;
        this.n = mat[0].length;

        Integer[][] dp = new Integer[m][n];
        int rslt = Integer.MAX_VALUE;
        for(int col = 0; col < n; col++){
            int res = helper(0, col, dp);
            rslt = Math.min(res, rslt);
        }
        return rslt;
    }
    private int helper(int row, int col, Integer[][] dp){
        if (row == m) return 0;
        if (col < 0 || col >= n) 
            return Integer.MAX_VALUE;
        if (dp[row][col] != null)
            return dp[row][col];
        int adjmin = helper(row + 1, col, dp);
        adjmin = Math.min(adjmin, helper(row+1, col - 1, dp) );
        adjmin = Math.min(adjmin, helper(row+1, col + 1, dp) );
        
        int rslt = mat[row][col] + adjmin;
        dp[row][col] = rslt;
        return dp[row][col];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna