class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        // flight cost from src to all locations
        // single source from src
        int[] dp = new int[n];
        for(int i = 0; i < n; i++){
            Arrays.fill(dp, Integer.MAX_VALUE);
        }
        dp[src] = 0;
        // do k + 1 relaxations (because of stops)
        for(int i = 0 ; i < k+1; i++){
            int[] copydp = dp.clone();
            for(int[] flt: flights){
                int  u = flt[0];
                int  v = flt[1];
                int  p = flt[2];
                if (copydp[u] != Integer.MAX_VALUE && 
                    copydp[u] + p < dp[v]){
                    dp[v] = p + copydp[u];
                }
            }
        }
        if (dp[dst] != Integer.MAX_VALUE)
            return dp[dst];
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna