class Solution {
    public int coinChange(int[] coins, int amount) {
        if (amount < 1) return 0;
        int[] dp = new int[amount + 1];
        dp[0] = 0;
        return helper(amount, coins, dp);   
    }
    private int helper(int remain, int[] coins, int[] count){
        if (remain < 0) return -1;
        if (remain == 0) return 0;
        if (count[remain] != 0)
            return count[remain];
        int min = Integer.MAX_VALUE;
        for(int coin: coins){
            int res = helper(remain - coin, coins, count);
            if (res >= 0 && res < min){
                min = 1 + res;
            }
        }
        count[remain] = (min == Integer.MAX_VALUE) ? -1 : min;
        return count[remain];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna