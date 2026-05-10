
class Solution {
    int[][] mat;
    int m, n, maxlen;
    private static final int[][] dirs = {
        {1,0},{-1,0},{0,1},{0,-1}
    };
    public int longestIncreasingPath(int[][] mat) {
        this.mat = mat;
        this.m = mat.length;
        this.n = mat[0].length;
        this.maxlen = 1;

        Integer[][] dp = new Integer[m][n];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                helper(i,j,dp);
            }
        }
        return maxlen;
    }
    private int helper(int u, int v, Integer[][] dp){
        if (!isValid(u, v)) 
            return 0;

        if (dp[u][v] != null)
            return dp[u][v];
        int curmaxlen = 1;    
        for(int[] dir: dirs){
            int nx = u + dir[0];
            int ny = v + dir[1];
            if (!isValid(nx, ny)) continue;
            if (mat[u][v] >= mat[nx][ny])
                continue;

            int curlen = 1 + helper(nx, ny, dp);
            curmaxlen = Math.max(curlen, curmaxlen);
        }
        dp[u][v] = curmaxlen;
        maxlen = Math.max(maxlen, curmaxlen);
        return dp[u][v];
    }
    private boolean isValid(int u, int v){
        if (u < 0 || u >= m || v < 0 || v >= n){
            return false;
        }
        return true;
    }
}