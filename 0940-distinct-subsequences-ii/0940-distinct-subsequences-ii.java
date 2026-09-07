class Solution {
    private static int MOD = (int)(1e9+7);
    public int distinctSubseqII(String s) {
        int n = s.length();
        int[] dp = new int[n+1];
        dp[0] = 1;

        int[] last = new int[26];
        Arrays.fill(last, -1);

        for(int i = 0; i < n; i++){
            int x = s.charAt(i) - 'a';
            dp[i+1] = dp[i]*2 % MOD;

            if (last[x] >= 0)
                dp[i+1] -= dp[ last[x] ];

            dp[i+1] %= MOD;
            last[x] = i ;
        }

        dp[n]--;
        if (dp[n] < 0) dp[n] += MOD;
        return dp[n];
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna