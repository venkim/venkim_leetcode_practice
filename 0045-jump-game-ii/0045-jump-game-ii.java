class Solution {
    public int jump(int[] nums) {
        int n = nums.length;
        Integer[] dp = new Integer[n];
        return helper(0, dp, nums);
    }
    private int helper(int sta, Integer[] dp, int[] nums){
        int n = nums.length;
        if (sta >= n - 1){
            return 0;
        }
        if (dp[sta] != null)
            return dp[sta];
        int rslt = n;
        for(int i = sta + 1; i <= sta + nums[sta] ; i++){
            int cursteps = 1 + helper(i, dp, nums);
            rslt = Math.min(rslt, cursteps);
        }
        dp[sta] = rslt;
        return dp[sta];
    }
}