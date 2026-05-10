class Solution {
    // subsequene means skip characters
    String s, t;
    int slen, tlen;
    public int numDistinct(String s, String t) {
        this.s = s;
        this.t = t;
        this.slen = s.length();
        this.tlen = t.length();
        Integer[][] dp = new Integer[slen][tlen];

        return helper(0,s, 0,t, dp);
    }
    private int helper(int sidx, String s, int tidx, String t, Integer[][] dp){
        // if either ran out
        if (sidx >= slen || tidx >= tlen){
            if (tidx >= tlen) return 1;
            return 0;
        }
        // not enough string in s - to match for t
        if (slen - sidx < tlen - tidx){
            return 0;
        }
        if (dp[sidx][tidx] != null)
            return dp[sidx][tidx];
        int rslt = 0;
        // skip current s position
        rslt = helper(sidx + 1, s, tidx, t, dp);
        if (s.charAt(sidx) == t.charAt(tidx)){
            rslt += helper(sidx + 1, s, tidx + 1, t , dp);
        }
        dp[sidx][tidx] = rslt;
        return rslt;
    }
}