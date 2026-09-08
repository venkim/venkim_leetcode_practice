class Solution {
    private static int MOD = (int)(1e9+7);
    // very trick solution
    // for each unique character when you append it to an existing set
    // you get twice the number -- i.e., existing + all those strings
    // or sets appended with this character. 
    // so you get dp[i+1] = 2 * dp[i]
    // assuming that you start with dp[0] = 1 for non existing or empty string
    // and dp[1] = 2 * dp[0] i.e., dp[1] = 2;
    // also last [ x ] = i where x is the representation i.e., x = chq - 'a'
    // Now if that position ith character isa duplicate 
    // then recurrence becomes dp[i+1] = 2*dp[i] - dp[ last[x] ] 
    //    where that last[x] -- stands for the last position where the same
    //    character was found. 
    //   prove this with simple cases "" is dp[0] and {"", "a"} as dp[i]
    //     and when you encounter the next "a"  you cannot count "a" twice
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