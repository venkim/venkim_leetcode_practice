class Solution {
    public int strangePrinter(String s) {
        s = removeDups(s); // any dups can be easily removed as they can b printed

        int n = s.length();
        System.out.println(" s is " + s);
        Integer[][] dp = new Integer[n][n];

        return minimumTurns(s, 0, n-1, dp);
    }
    private int minimumTurns(String s, int lft, int rgt, Integer[][] dp){
        if (lft > rgt) return 0;
        if (dp[lft][rgt] != null) return dp[lft][rgt];
        int minTurns =  1 + minimumTurns(s, lft + 1, rgt, dp);

        for(int i = 1 + lft; i <= rgt; i++){
            if (s.charAt(lft) == s.charAt(i)){
                int lftSide = minimumTurns(s, lft, i - 1,  dp);
                int rgtSide = minimumTurns(s, i + 1, rgt,  dp);
                minTurns = Math.min(minTurns, lftSide + rgtSide);
            }
        }
        dp[lft][rgt] = minTurns;
        return dp[lft][rgt];
    }
    private String removeDups(String s){
        int i = 0, n = s.length();
        StringBuilder sb = new StringBuilder();
        while (i < n){
            char curchar = s.charAt(i);
            sb.append(curchar);
            while (i < n && curchar == s.charAt(i)){
                i++;
            }
        }
        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna