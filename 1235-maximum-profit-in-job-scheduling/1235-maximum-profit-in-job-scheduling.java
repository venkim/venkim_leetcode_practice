class Solution {
    int n ;
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        this.n = startTime.length;
        int[][] jobpft = new int[n][3];
        for(int i = 0; i < n; i++){
            jobpft[i][0] = startTime[i];
            jobpft[i][1] = endTime[i];
            jobpft[i][2] = profit[i];
        }

        // sort by start time
        Arrays.sort(jobpft, (u, v)-> Integer.compare(u[0], v[0]));
        Arrays.sort(startTime);

        // dp[i] stands for taking the ith job + whatever possible later on.
        //                  or not taking the ith job - but doing something else 
        Integer[] dp = new Integer[n];
        return helper(0, jobpft,startTime, dp);
    }
    private int helper(int staidx, int[][] jobpft, int[] statime, Integer[] dp){
        if (staidx >= n) return 0;
        if (dp[staidx] != null) return dp[staidx];
        int notake = helper(staidx + 1, jobpft, statime, dp);
        // i.e., find the next best index you can take after completion of this job i.e., jobpft[staidx][1]
        int nxtidx = findNext(statime, jobpft[staidx][1]);
        int take = jobpft[staidx][2] + helper(nxtidx, jobpft, statime, dp);
        dp[staidx] = Math.max(take, notake);
        return dp[staidx];
    }
    private int findNext(int[] statime, int endtime){
        int lft = 0, rgt = n-1, rslt = rgt + 1;
        while (lft <= rgt){
            int mid = lft + (rgt - lft)/2;
            if (statime[mid] < endtime){
                lft = mid + 1;
            } else {
                rslt = mid;
                rgt = mid - 1;
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna