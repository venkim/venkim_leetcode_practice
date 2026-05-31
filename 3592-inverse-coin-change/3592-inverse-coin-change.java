class Solution {
    public List<Integer> findCoins(int[] numWays) {
        int n = numWays.length;
        int[] dp = new int[1+n];
        dp[0] = 1;
        for(int i = 0; i  < n; i++){
            dp[i+1] = numWays[i];
        }
        List<Integer> coins = new ArrayList<>();
        for(int i = 1; i < dp.length; i++){
            if (dp[i] == 0) continue;
            if (dp[i] > 1) return new ArrayList<>();
            coins.add(i);
            for(int x = n; x >= i; x--){
                dp[x] -= dp[x-i];
                if (dp[x] < 0) return new ArrayList<>();
            }
        }
        return coins;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna