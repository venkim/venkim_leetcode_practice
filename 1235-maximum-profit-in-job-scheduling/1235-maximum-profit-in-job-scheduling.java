class Solution {
    int n;
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        this.n = profit.length;
        int[][] jobpft = new int[n][3];
        for(int i = 0; i < n; i++){
            jobpft[i][0] = startTime[i];
            jobpft[i][1] = endTime[i];
            jobpft[i][2] = profit[i];
        }
        // sort by start time
        Arrays.sort(jobpft, new Comparator<int[]>(){
            public int compare(int[] u, int[] v){
                return u[0] - v[0];
            }
        });

        Arrays.sort(startTime);
        Integer[] dp = new Integer[n];
        return maxpfter(0, jobpft, startTime, dp);
    }
    private int maxpfter(int idx, int[][] jobpft, int[] startTime, Integer[] dp){
        if (idx >= this.n) return 0;
        if (dp[idx] != null) return dp[idx];
        // notake
        int notake = maxpfter(idx + 1, jobpft, startTime, dp);
        // take
        // first find index that is right after or at the end time of this job
        int nxtidx = getNextIdx(startTime, jobpft[idx][1]);
        int take = jobpft[idx][2] + maxpfter(nxtidx, jobpft, startTime, dp);
        dp[idx] = Math.max(notake, take);
        return dp[idx];
    }
    private int getNextIdx(int[] a, int tgt){
        int lft = 0, rgt = n-1, rslt = n;
        while (lft <= rgt){
            int mid = lft + (rgt - lft)/2;
            if (a[mid] < tgt){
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