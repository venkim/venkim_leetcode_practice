class Solution {
    public int fib(int n) {
        Integer[] dp = new Integer[1+n];
        return helper(n, dp);
    }
    private int helper(int u, Integer[] dp){
        if (u == 0) return 0;
        if (u == 1) return 1;
        if (dp[u] != null) return dp[u];
        int rslt = 0;
        rslt = helper(u-1, dp) + helper(u-2, dp);
        dp[u] = rslt;
        return dp[u];
    }
}