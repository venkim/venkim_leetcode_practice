class Solution {
    public int removeCoveredIntervals(int[][] intervals) {
        Arrays.sort(intervals, new Comparator<int[]>(){
            public int compare(int[] u, int[] v){
                if (u[0] == v[0]){
                    return v[1] - u[1];
                }
                return u[0] - v[0];
            }
        });
        int n = intervals.length;
        int count = 0;
        List<int[]> lst = new ArrayList<>();

        int[] prev = new int[]{0,0};
        for(int i = 0; i < n ; i++){
            int[] curr = intervals[i];
            if (curr[1] > prev[1]){
                count += 1;
                prev = curr;
            }
        }
        return count;
    }
    private boolean isOverlap(int[] p,int[] curr){
        if (Math.max(p[0], curr[0]) < Math.min(p[1], curr[1])){
            return true;
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna