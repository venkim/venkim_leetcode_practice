class Solution {
    public int rob(int[] a) {
        int n = a.length;
        if (n == 1) return a[0];
        int s1 = simpleRob(a, 0, n-2);
        int s2 = simpleRob(a, 1, n-1);

        return Math.max(s1, s2);
    }
    private int simpleRob(int[] a, int lo, int hi){
        int n = (hi - lo + 1);
        int[][] dp = new int[n][2];
        dp[lo - lo][0] = 0;
        dp[lo - lo][1] = a[lo];
        //System.out.println("lo = " + lo + " hi = " + hi);
        for(int i = lo + 1; i <= hi; i++){
            //System.out.println("i in this iter " + i );
            dp[i - lo][0] = Math.max(dp[i-1- lo][0], dp[i-1 - lo][1]);    // better of prev rob, norob
            dp[i - lo][1] = Math.max(dp[i-1- lo][0] + a[i], dp[i-1- lo][1]); // no rob yday + steal, yday steal
        }
        return Math.max(dp[hi - lo][0], dp[hi - lo][1]);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna