class Solution {
    public int stoneGameV(int[] stoneValue) {
        int n = stoneValue.length;
        long[] pfxsum = new long[1+n];
        for(int i = 0;i < n; i++)
            pfxsum[i+1] = pfxsum[i] + stoneValue[i];
        
        int[][] dp = new int[n][n];
        for(int[] row: dp){
            Arrays.fill(row, -1);
        }
        return solve(stoneValue, 0, n-1, dp, pfxsum);
    }

    private int solve(int[] a, int lft, int rgt, int[][] dp, long[] pfxsum){
        if (lft >= rgt) 
            return 0;
        if (dp[lft][rgt] != -1)
            return dp[lft][rgt];

        int rslt = 0;
        int lftsum = 0;
        int rgtsum = (int)(pfxsum[rgt + 1] - pfxsum[lft]); 

        for(int k = lft; k < rgt; k++){
            lftsum += a[k];
            rgtsum -= a[k];

            if (lftsum < rgtsum){
                if (rslt >= 2 * lftsum)
                    continue;
                
                rslt = Math.max(rslt, lftsum + solve(a, lft, k, dp, pfxsum));
            } else if (lftsum > rgtsum){
                if (rslt >= 2 * rgtsum)
                    break;
                rslt = Math.max(rslt, rgtsum + solve(a, k+1, rgt, dp,pfxsum));
            } else {
                rslt = Math.max(rslt, 
                            Math.max(
                    lftsum + solve(a, lft, k, dp, pfxsum),
                    rgtsum + solve(a, k+1, rgt, dp, pfxsum)
                    ) );
            }
        }
        return dp[lft][rgt] = rslt;
    }

}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna