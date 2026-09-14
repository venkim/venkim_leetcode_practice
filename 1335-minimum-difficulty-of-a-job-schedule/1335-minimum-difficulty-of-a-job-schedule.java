class Solution {
    int d, numjobs;
    int[] jd;
    public int minDifficulty(int[] jobDifficulty, int d) {
        this.jd = jobDifficulty;
        this.d = d;
        this.numjobs = jobDifficulty.length;

        if (numjobs < d) return -1;
        // indexed by numjobs left and number of days left
        Integer[][] dp = new Integer[numjobs][d+1];
        return helper(0, d,  dp);
    }
    private int helper(int stajobidx, int daysleft, Integer[][] dp){
        if (numjobs - stajobidx < daysleft){
            return Integer.MAX_VALUE;
        }
        if (daysleft == 1){
            int rslt = jd[stajobidx];
            // have to finish all jobs today
            for(int i = stajobidx; i < numjobs; i++){
                rslt = Math.max(rslt, jd[i]);
            }
            return rslt;
        }
        if (dp[stajobidx][daysleft] != null) 
            return dp[stajobidx][daysleft];

        int rslt = Integer.MAX_VALUE;
        int curmaxjd = jd[stajobidx];
        for(int i = stajobidx; i < numjobs; i++){
            curmaxjd = Math.max(curmaxjd, jd[i]);
            int restjd = helper(i+1, daysleft - 1, dp);
            if (restjd != Integer.MAX_VALUE){
                rslt = Math.min(rslt, curmaxjd + restjd);
            } else {
                break;
            }
        }
        dp[stajobidx][daysleft] = rslt;
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna