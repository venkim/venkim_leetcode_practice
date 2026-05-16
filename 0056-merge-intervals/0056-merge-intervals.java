class Solution {
    public int[][] merge(int[][] intervals) {
        List<int[]> lst = new ArrayList<>();
        if (intervals == null || intervals.length == 1)
            return intervals;
        Arrays.sort(intervals, new Comparator<int[]>(){
            public int compare(int[] u, int[] v){
                return u[0] - v[0];
            }
        });
        int[] prev = new int[2];
        prev[0] = intervals[0][0];
        prev[1] = intervals[0][1];
        int n = intervals.length;

        for(int i = 1; i < n; i++){
            int[] curr = intervals[i];
            if (overlap(prev, curr)){
                prev[1] = Math.max(prev[1], curr[1]);
            } else {
                lst.add(new int[]{prev[0], prev[1]});
                prev[0] = curr[0];
                prev[1] = curr[1];
            }
        }
        lst.add(new int[]{prev[0],prev[1]});
        int[][] rslt = new int[lst.size()][2];
        for(int i = 0; i < rslt.length; i++){
            rslt[i][0] = lst.get(i)[0];
            rslt[i][1] = lst.get(i)[1];
        }
        return rslt;
    }
    private boolean overlap(int[] u, int[] v){
        return Math.max(u[0],v[0]) <= Math.min(u[1],v[1]);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna