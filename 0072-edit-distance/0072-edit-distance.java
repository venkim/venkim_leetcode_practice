class Solution {
    public int minDistance(String word1, String word2) {
        if (word1 == null && word2 == null) return 0;
        if (word1 == null || word1.length() == 0) return word2.length();
        if (word2 == null || word1.length() == 0) return word1.length();
        if (word1.equals(word2)) return 0;
        int m = word1.length(), n = word2.length();
        Integer[][] dp = new Integer[m][n];
        return helper(0, word1, 0, word2, dp); 
    }
    private int helper(int i, String word1, int j, String word2, Integer[][] dp){
        int m = word1.length(), n = word2.length();
        if (i >= m) return n - j;
        if (j >= n) return m - i;

        if (dp[i][j] != null) return dp[i][j];
        int rslt = Integer.MAX_VALUE;
        if (word1.charAt(i) == word2.charAt(j)){
            dp[i][j] = helper(i + 1, word1, j + 1, word2, dp);
        } else {
            int insert = 1 + helper(i+1, word1, j, word2, dp);
            int delete = 1 + helper(i, word1, j+1, word2, dp);
            int replace = 1 + helper(i+1, word1, j+1, word2, dp);
            dp[i][j] = Math.min(insert, Math.min(delete, replace));
        }
        return dp[i][j];
    }
}