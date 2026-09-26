class Solution {
    int n;
    public long countIntersectingIntervals(int[][] intervals) {
        Arrays.sort(intervals, new Comparator<int[]>(){
            public int compare(int[] u, int[] v){
                if (u[0] != v[0])
                    return u[0] - v[0];
                return u[1] - v[1];
            }
        });
        this.n = intervals.length;
        long rslt = 0;
        for(int i = 0; i < n-1; i++){
           int endpt = intervals[i][1];
           int upperidx = findUpper(intervals, i, endpt);

           rslt += 1l * (upperidx - i);
           // System.out.println(" i is : " + i + " upperidx : " + upperidx + " rslt : " + rslt);
        }
        return rslt;
    }
    private int findUpper(int[][] intervals, int j, int endpt){
        int lft = j, rgt = n - 1;
        int rslt = lft;
        while (lft <= rgt){
            int mid = lft + (rgt - lft)/2;
            if (intervals[mid][0] <= endpt){
                rslt = mid;
                lft = mid + 1;
            } else {
                rgt = mid - 1;
            }
        }
        return rslt;
    }
    private boolean doTheyIntersect(int[] u, int[] v){
        int lft = Math.max(u[0], v[0]);
        int rgt = Math.min(u[1], v[1]);
        if (lft <= rgt) return true;
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna