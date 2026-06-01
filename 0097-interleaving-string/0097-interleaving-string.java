class Solution {
    int m, n, k;
    public boolean isInterleave(String s1, String s2, String s3) {
        this.m = s1.length();
        this.n = s2.length();
        this.k = s3.length();
        if (m + n != k){
            return false;
        }

        Boolean[][] dp = new Boolean[m][n];
        return helper(0, s1, 0, s2, 0, s3, dp);
    }
    private boolean helper(int i, String s1, int j, String s2,
        int k, String s3, Boolean[][] dp){
        if (i == m && j == n && k == m + n){
            return true;
        }
        if (i == m){
            return s2.substring(j).equals(s3.substring(k));
        }
        if (j == n){
            return s1.substring(i).equals(s3.substring(k));
        }
        if (dp[i][j] != null) 
            return dp[i][j];
        boolean rslt = false;
        if (s1.charAt(i) == s3.charAt(k)){
            rslt = rslt | helper(i+1, s1, j, s2, k+1, s3, dp);
        }
        if (s2.charAt(j) == s3.charAt(k)){
            rslt = rslt | helper(i, s1, j+1, s2, k+1, s3, dp);
        }
        dp[i][j] = rslt;
        return dp[i][j];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna