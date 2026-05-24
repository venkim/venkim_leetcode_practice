class Solution {
    int[] arr;
    int d;
    int n;
    public int maxJumps(int[] arr, int d) {
        this.arr = arr;
        this.n = arr.length;
        this.d = d;
        // max indices that can be reached from i
        Integer[] dp = new Integer[n];
        for(int i = 0; i < n; i++){
            helper(i, dp);
        }
        int rslt = 0;
        for(int i = 0; i < n; i++){
            rslt = Math.max(rslt, dp[i]);
        }
        return rslt;
    }
    private int helper(int u, Integer[] dp){
        if (!isValid(u)) return 0;
        if (dp[u] != null) return dp[u];
        int rslt = 1;
        for(int ix = Math.max(0, u - 1); ix >= Math.max(0, u - d) && arr[u] > arr[ix]; ix -= 1){
            int cur = 1 + helper(ix, dp);
            rslt = Math.max(rslt, cur);
        }
        for(int ix = Math.min(n-1, u + 1); ix <= Math.min(n-1, u + d) && arr[u] > arr[ix]; ix += 1){
            int cur = 1 + helper(ix, dp);
            rslt = Math.max(rslt, cur);
        }
        dp[u] = rslt;
        return dp[u];
    }
    private boolean isValid(int u){
        if (u < 0 || u >= n) return false;
        return true;
    }

}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna