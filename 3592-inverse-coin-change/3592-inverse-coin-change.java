class Solution {
    public List<Integer> findCoins(int[] numways) {
        int n = numways.length;
        int[] dp = new int[1+n];
        dp[0] = 1;
        for(int i = 0; i < n; i++){
            dp[i+1] = numways[i];
        }
        List<Integer> rslt = new ArrayList<>();
        for(int i = 1; i < dp.length; i++){
            if (dp[i] > 1) return new ArrayList<>();
            if (dp[i] == 0) continue;
            rslt.add(i);
            for(int v = n; v >= i; v--){
                dp[v] -= dp[v-i];
                if (dp[v] < 0) return new ArrayList<>();
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna