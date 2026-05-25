class Solution {
    public List<Integer> findCoins(int[] numWays) {
        int n = numWays.length;
        int[] dp = new int[1+n];
        dp[0]  = 1;
        for(int i = 0; i < n; i++){
            dp[i+1] = numWays[i];
        }
        List<Integer> rslt = new ArrayList<>();
        for(int a = 1; a <= n; a++){
            if (dp[a] > 1) return new ArrayList<>();
            if (dp[a] == 0) continue;
            rslt.add(a);
            for(int v = n; v >= a; v--){
                dp[v] -= dp[v-a];
                if (dp[v] < 0) return new ArrayList<>();
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna