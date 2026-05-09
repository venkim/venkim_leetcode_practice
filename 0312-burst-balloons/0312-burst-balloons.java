class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        // introduce two new balloons
        int[] a = new int[2+n];

        a[0] = 1;
        a[1+n] = 1;
        n = n + 2;
        for(int i = 0; i < nums.length; i++){
            a[i+1] = nums[i];
        }
        Integer[][] dp = new Integer[n][n];
        // exclude the artificial balloons
        return helper(1, n-2, a, dp);
    }
    private int helper(int lo, int hi, int[] a, Integer[][] dp){
        if (lo > hi) return 0;
        if (dp[lo][hi] != null) return dp[lo][hi];
        int rslt = 0;
        for(int i = lo; i <= hi; i++){
            int burstlft = helper(lo, i-1, a, dp);
            int burstrgt = helper(i+1, hi, a, dp);
            int iburst = a[lo-1] * a[i] * a[1+hi];
            rslt = Math.max(rslt, burstlft + burstrgt + iburst);
        }
        dp[lo][hi] = rslt;
        return rslt;
    }
}