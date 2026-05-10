class Solution {
    private static int[][] dirs = {
        {1,0},{0,1}
    };
    int m, n;
    public int uniquePaths(int m, int n) {
        this.m = m;
        this.n = n;
        Integer[][] dp = new Integer[m][n];
        return helper(0, 0, dp);
    }
    private int helper(int starow, int stacol, Integer[][] dp){
        if (starow == m-1 && stacol == n-1){
            return 1;
        }
        if (dp[starow][stacol] != null){
            return dp[starow][stacol];
        }
        int rslt = 0;
        for(int[] dir: dirs){
            int nx = starow + dir[0];
            int ny = stacol + dir[1];
            if (!isValid(nx, ny)){
                continue;
            }
            rslt += helper(nx, ny, dp);
        }
        dp[starow][stacol] = rslt;
        return rslt;
    }
 
    private boolean isValid(int u, int v){
        if (u < 0 || u >= m || v < 0 || v >= n) 
            return false;
        return true;
    } 
}