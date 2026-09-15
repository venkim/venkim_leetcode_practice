class Solution {
    public int maxPalindromes(String s, int k) {
        int n = s.length();
        Boolean[][] dp = new Boolean[n][n];

        for(int len = 1; len <= n; len++){
            for(int lft = 0; lft + len <= n; lft++){
                int rgt = lft + len - 1;
                if (s.charAt(lft) == s.charAt(rgt)){
                    if (len <= 2 || dp[lft + 1][rgt - 1]){
                        dp[lft][rgt] = true;
                    } else {
                        dp[lft][rgt] = false;
                    }
                } else {
                    dp[lft][rgt] = false;
                }
            }
        }

        int[] numpalins = new int[n+1];
        for(int i = 1; i <= n; i++){
            numpalins[i] = numpalins[i-1];
            for(int j = 0; j + k <= i; j++){
                if (dp[j][i-1]){
                    numpalins[i] = Math.max(numpalins[i], numpalins[j] + 1);
                }
            }
        }
        return numpalins[n];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna