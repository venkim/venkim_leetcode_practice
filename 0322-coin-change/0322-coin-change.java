class Solution {
    public int coinChange(int[] coins, int amount) {
        if (amount < 1) return 0;
        int[] dp = new int[1 + amount];
        dp[0] = 0;
        return helper(amount, coins, dp);
    }
    private int helper(int remain, int[] coins, int[] dp){
        if (remain < 0) return -1;
        if (remain == 0) return 0;
        if (dp[remain] != 0)
            return dp[remain];
        int min = Integer.MAX_VALUE;
        for(int coin: coins){
            int res = helper(remain - coin, coins, dp);
            if (res >= 0 && res < min){
                min = 1 + res;
            }
        }
        dp[remain] = (min == Integer.MAX_VALUE) ? - 1 : min;
        return dp[remain];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna