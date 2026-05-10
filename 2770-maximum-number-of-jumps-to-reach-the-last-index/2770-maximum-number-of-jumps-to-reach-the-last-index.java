class Solution {
    int[] a;
    int n;
    public int maximumJumps(int[] nums, int target) {
        this.a = nums;
        this.n = a.length;
        
        Integer[] dp = new Integer[n];
        int rslt = helper(0, target, dp);
        return (rslt < 0) ? -1 : rslt;
    }
    private int helper(int sta, int target, Integer[] dp){
        if (sta == n-1) 
            return 0;
        if (dp[sta] != null){
            return dp[sta];
        }
        int rslt = Integer.MIN_VALUE;
        for(int j = sta + 1; j < n; j += 1){
            if (Math.abs(a[j] - a[sta]) <= target){
                rslt = Math.max(rslt, 1 + helper(j, target, dp));
            }
        }
        dp[sta] = rslt;
        return dp[sta];
    }
}