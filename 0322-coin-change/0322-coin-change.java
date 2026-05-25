class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount+1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        int n = coins.length;
        Arrays.sort(coins);
        // here it is the number of coins which is 0 for 0 amount
        dp[0] = 0;

        for(int amt = 1; amt <= amount; amt += 1){
            for(int j = 0; j < n; j++){
                if (amt >= coins[j] && dp[amt-coins[j]] != Integer.MAX_VALUE){
                    dp[amt] = Math.min(dp[amt], 1 + dp[amt - coins[j]]);
                }
            }
        }
        if (dp[amount] == Integer.MAX_VALUE)
            return -1;
        return dp[amount];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna