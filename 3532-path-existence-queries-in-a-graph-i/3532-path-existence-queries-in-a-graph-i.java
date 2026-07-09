class Solution {
    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        int[] groupid = new int[n];
        for(int i = 1; i < n; i++){
            if (nums[i] - nums[i-1] > maxDiff){
                groupid[i] = groupid[i-1] + 1;
            } else {
                groupid[i] = groupid[i-1];
            }
        }

        int qlen = queries.length;
        boolean[] rslt = new boolean[qlen];
        for(int i = 0; i < qlen; i++){
            int u = queries[i][0];
            int v = queries[i][1];
            if (groupid[v] == groupid[u]){
                rslt[i] = true; 
            }  else {
                rslt[i] = false;
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna