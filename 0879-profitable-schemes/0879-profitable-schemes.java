class Solution {
    int MOD = (int)(1e9 + 7);
    int[][][] dp = new int[101][101][101];

    public int profitableSchemes(int n, int minProfit, int[] group, int[] profit) {
        for(int i = 0; i <= group.length; i++){
            for(int j = 0; j <= n; j++){
                Arrays.fill(dp[i][j], -1);
            }
        }
        return helper(0, 0, 0, n, minProfit, group, profit);
    }

    private int helper(int idx, int count, int profit, int n, int minProfit, int[] group, int[] profits){
        if (idx >= group.length){
            return profit >= minProfit ? 1: 0;
        }
        if (dp[idx][count][profit] != -1){
            return dp[idx][count][profit];
        }
        int totalways = helper(idx + 1, count, profit, n, minProfit, group, profits);
        if (count + group[idx] <= n){
            totalways += helper(idx + 1, count + group[idx], Math.min(minProfit, profit + profits[idx]), n, minProfit, group, profits);
        }
        return dp[idx][count][profit] = totalways % MOD;
    }

}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna