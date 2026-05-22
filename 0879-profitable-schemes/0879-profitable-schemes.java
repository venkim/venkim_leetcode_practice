class Solution {
    private static final int MOD = (int)(1e9+7);
    int[] group, profit;
    int n;
    int minProfit;
    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        this.n = n;
        this.minProfit = minProfit;
        this.group = group;
        this.profit = profit;

        // index (100 max), profit, group
        Integer[][][] dp = new Integer[101][101][101];

        // index, profitsofar, countMembers
        return helper(0, 0,  n, dp);
    }
    private int helper(int idx, int profitsofar, int members, Integer[][][] dp){
        if (idx >= profit.length){
            if (profitsofar >= minProfit)
                return 1;
            return 0;
        }
        if (dp[idx][profitsofar][members] != null){
            return dp[idx][profitsofar][members];
        }
        int totways = helper(idx+1, profitsofar, members, dp);
        if (members >= group[idx]){
            totways = (totways + helper(idx+1, Math.min(minProfit, profitsofar + profit[idx]), members - group[idx], dp) ) % MOD;
        }
        dp[idx][profitsofar][members] = totways;
        return totways;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna