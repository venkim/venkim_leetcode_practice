class Solution {
    public int maxDistance(int[] colors) {
        int n = colors.length;
        int lo = 0, hi = n-1;
        int rslt = 0;
        Integer[][] dp = new Integer[n][n];
        return getDis(0, n-1, colors, dp);
    }
    private int getDis(int u, int v, int[] colors, Integer[][] dp){
        if (u >= v) return 0;
        if (dp[u][v] != null) return dp[u][v];
        int rslt = 0;
        if (colors[u] != colors[v]){
            rslt = v - u;
        } else {
            rslt = Math.max(getDis(u+1, v, colors, dp), 
                            getDis(u, v-1, colors, dp));
        }
        dp[u][v] = rslt;
        return dp[u][v];
    }
}