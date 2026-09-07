class Solution {
    String s,t;
    int slen, tlen;
    public int numDistinct(String s, String t) {
        this.s = s;
        this.t = t;
        this.slen = s.length();
        this.tlen = t.length();

        Integer[][] dp = new Integer[slen][tlen];
        return helper(s, 0, t, 0, dp);
    }
    private int helper(String s, int sidx, String t, int tidx, Integer[][] dp){
        if (sidx >= slen || tidx >= tlen){
            if (tidx >= tlen){
                return 1;
            }
            return 0;
        }
        if (slen - sidx < tlen - tidx){
            return 0;
        }
        if (dp[sidx][tidx] != null){
            return dp[sidx][tidx];
        }
        int rslt = 0;
        rslt = helper(s, sidx + 1, t, tidx, dp);
        if (s.charAt(sidx) == t.charAt(tidx)){
            rslt += helper(s, sidx + 1, t, tidx + 1, dp);
        }
        dp[sidx][tidx] = rslt;
        return dp[sidx][tidx];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna