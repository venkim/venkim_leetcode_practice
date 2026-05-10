class Solution {
    public int numDistinct(String s, String t) {
        int slen = s.length();
        int tlen = t.length();
        Integer[][] dp = new Integer[1+slen][1+tlen];
        // dp[i][j] represents the number of matches at i, j
        return recurse(0, s, 0, t, dp);
    }
    private int recurse(int sidx, String s, int tidx, String t, Integer[][] dp){
        // we have reached the end of either string
        if (tidx >= t.length() || sidx >= s.length()){
            // we did find a full match
            if (tidx >= t.length()){
                return 1;
            }
            // we did not find a match as t did not reach end and s reached end
            return 0;
        }
        // if there is less of s than the length of t remaining - return 0
        if (s.length() - sidx < t.length() - tidx){
            return 0;
        }
        // if we already came here earlier use it
        if (dp[sidx][tidx] != null){
            return dp[sidx][tidx];
        }
        // first time here - so calculate
        dp[sidx][tidx] = recurse(sidx+1, s, tidx, t , dp); 
        if (s.charAt(sidx) == t.charAt(tidx)){
            // we can also advance tidx if match exists at this position
            dp[sidx][tidx] += recurse(sidx+1, s, tidx+1, t , dp); 
        }
        return dp[sidx][tidx];
    }
}