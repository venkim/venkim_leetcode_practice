class Solution {
    public int minDistance(String word1, String word2) {
        if (word1 == null && word2 == null) return 0;
        if (word1 == null || word1.isEmpty()){
            return word2.length();
        }
        if (word2 == null || word2.isEmpty()){
            return word1.length();
        }
        if (word1.equals(word2)){
            return 0;
        }
        int m = word1.length(), n = word2.length();
        Integer[][] dp = new Integer[m][n];
        
        return helper(0, word1, 0, word2, dp);
    }
    private int helper(int i, String wd1, int j, String wd2, Integer[][] dp){
        if (i >= wd1.length())
            return wd2.length() - j;
        
        if (j >= wd2.length())
            return wd1.length() - i;
        
        if (dp[i][j] != null)
            return dp[i][j];
        int rslt = Integer.MAX_VALUE;
        if (wd1.charAt(i) == wd2.charAt(j)){
            dp[i][j] = helper(i+1, wd1, j+1, wd2, dp);
            return dp[i][j];
        }
        int insert = 1 + helper(i+1, wd1, j, wd2, dp);
        int delete = 1 + helper(i, wd1, j+1, wd2, dp);
        int replace = 1 + helper(i+1, wd1, j+1, wd2, dp);
        
        dp[i][j] =  Math.min(insert, Math.min(delete, replace));
        return dp[i][j];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna