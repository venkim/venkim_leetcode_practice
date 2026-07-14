class Solution {
    public static final int MOD = (int)(1e9+7);
    public int subsequencePairCount(int[] nums) {
        int mx = 0;
        for(int x: nums){
            mx = Math.max(mx, x);
        }

        // 
        int[][] dp = new int[1+mx][1+mx];
        dp[0][0] = 1;
        for(int num: nums){
            int[][] ndp = new int[mx+1][mx+1];
            for(int j = 0; j <= mx; j++){
                int divisor1 = gcd(j, num);
                for(int k = 0; k <= mx; k++){
                    int val = dp[j][k];
                    if (val == 0){
                        continue;
                    }
                    int divisor2 = gcd(k, num);
                    ndp[j][k] = (ndp[j][k] + val) % MOD;
                    ndp[divisor1][k] = (ndp[divisor1][k] + val) % MOD;
                    ndp[j][divisor2] = (ndp[j][divisor2] + val) % MOD;
                }
            }
            dp = ndp; 
        }

        int rslt = 0;
        for(int j = 1; j <= mx; j++){
            rslt = (rslt + dp[j][j]) % MOD;
        }
        return rslt;
    }

    private int gcd(int u, int v){
        if (u > v)
            return gcd(v, u);
        if (u == 0) return v;
        return gcd(v-u, u);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna