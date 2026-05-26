class Solution {
    // 0 1 2 ... n-1
    int n;
    int[] a;
    public int rob(int[] a) {
        if (a == null || a.length == 0)
            return 0;
        if (a.length == 1){
            return a[0];
        }
        if (a.length == 2){
            return Math.max(a[0],a[1]);
        }
        this.a = a;
        this.n = a.length;
        // now 0 and n-1 are connected
        // so if you rob 0 and n-1 - you are done
        // 0 to n-2 and 1 to n-1
        int opt1 = rob(0, n-2);
        int opt2 = rob(1, n-1);
        return Math.max(opt1, opt2);
    }
    //
    public int rob(int lo, int hi){
        int[][] dp = new int[n][2];
        // dp[i][0] - dont rob that house
        // dp[i][1] - rob that house
        dp[lo][0] = 0;
        dp[lo][1] = a[lo];
        for(int i = lo + 1; i <= hi; i++){
            // dont rob ith (does not matter if you robbed previous or not)
            dp[i][0] = Math.max(dp[i-1][0], dp[i-1][1]);
            // either we rob - or we can more happy with previous rob
            dp[i][1] = Math.max(dp[i-1][0] + a[i], dp[i-1][1]);
        }
        return Math.max(dp[hi][0],dp[hi][1]);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna