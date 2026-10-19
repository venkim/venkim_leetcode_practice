class Solution {
    long[][] dp;
    int n;
    private static int MOD = (int)(1e9 + 7);
    public int numOfWays(int[] nums) {
        List<Integer> lst = new ArrayList<>();
        this.n = nums.length;

        dp = new long[n+1][n+1];
        populateComb(dp);
        for(int x: nums) lst.add(x);

        return countWays(lst) - 1;
    }
    private void populateComb(long[][] dp){
        for(int i = 0; i <= n; i++){
            dp[i][0] = 1;
            for(int j = 1; j <= i; j++){
                dp[i][j] = (dp[i-1][j-1] + dp[i-1][j]) % MOD;
            }
        }
    }

    private int countWays(List<Integer> lst){
        if (lst.size() <= 2) return 1;
        List<Integer> lft = new ArrayList<>();
        List<Integer> rgt = new ArrayList<>();

        int rootval = lst.get(0);
        for(int i = 1; i < lst.size(); i++){
            int cand = lst.get(i);
            if (cand < rootval){
                lft.add( cand );
            } else {
                rgt.add( cand );
            }
        }

        long lftCount = countWays(lft);
        long rgtCount = countWays(rgt);

        return (int)( (
            (lftCount * rgtCount) % MOD) * (dp[lst.size() - 1][lft.size()]) % MOD );
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna