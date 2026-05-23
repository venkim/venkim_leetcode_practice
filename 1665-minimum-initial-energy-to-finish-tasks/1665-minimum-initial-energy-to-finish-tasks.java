class Solution {
    int[][] tasks;
    int n;
    public int minimumEffort(int[][] tasks) {
        this.n = tasks.length;
        Arrays.sort(tasks, new Comparator<int[]>(){
            public int compare(int[] u, int[] v){
                int udiff = u[1] - u[0];
                int vdiff = v[1] - v[0];
                return vdiff - udiff;
            }
        });
        this.tasks = tasks;
        int lo = 0, hi = Integer.MAX_VALUE;
        int rslt = hi;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (isPossibleStart(mid)){
                rslt = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return rslt;
    }
    private boolean isPossibleStart(int u){
        int curr = u;
        int idx = 0;
        while (idx < n){
            if (curr >= tasks[idx][1]){
                curr -= tasks[idx][0];
                idx += 1;
            } else {
                return false;
            }
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna