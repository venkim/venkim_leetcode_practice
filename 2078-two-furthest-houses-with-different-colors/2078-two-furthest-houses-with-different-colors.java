class Solution {
    public int maxDistance(int[] colors) {
        int n = colors.length;
        Integer[][] dp = new Integer[n][n];
        return getDis(0, n-1, colors, dp);
    }
    private int getDis(int lo, int hi, int[] colors, Integer[][] dp){
        if (lo > hi) return 0;
        if (colors[lo] != colors[hi]){
            dp[lo][hi] = hi - lo;
            return dp[lo][hi];
        }
        if (dp[lo][hi] != null){
            return dp[lo][hi];
        }
        int rslt = 1 + colors.length;
        rslt = Math.max( getDis(lo + 1, hi, colors, dp), 
                         getDis(lo, hi - 1, colors, dp) );
        dp[lo][hi] = rslt;
        return rslt;
    }
}