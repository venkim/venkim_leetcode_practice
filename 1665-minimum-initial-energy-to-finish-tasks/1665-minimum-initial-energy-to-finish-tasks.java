class Solution {
    int[][] tasks;
    int n;
    public int minimumEffort(int[][] tasks) {
        this.tasks = tasks;
        this.n = tasks.length;
        Arrays.sort(tasks, new Comparator<int[]>(){
            public int compare(int[] u, int[] v){
                int fdiff = u[1] - u[0];
                int ldiff = v[1] - v[0];
                return ldiff - fdiff;   // reverse sort by difference
            }
        });

        int lo = 1, hi = Integer.MAX_VALUE, rslt = hi;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (isPossible(mid)){
                hi = mid - 1;
                rslt = mid;
            } else {
                lo = mid + 1;
            }
        }
        return rslt;
    }
    private boolean isPossible(int tgt){
        int curr = tgt;
        for(int i = 0; i < n; i++){
            if (curr < tasks[i][1]){
                return false;
            }
            curr -= tasks[i][0];
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna