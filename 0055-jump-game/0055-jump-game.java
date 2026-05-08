class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        Boolean[] dp = new Boolean[n];
        return helper(0, nums, dp);
    }
    private boolean helper(int sta, int[] nums, Boolean[] dp){
        int n = nums.length;
        if (sta == n - 1){
            dp[sta] = true;
            return true;
        }
        if (dp[sta] != null) 
            return dp[sta];
        boolean rslt = false;
        if (nums[sta] == 0){
            dp[sta] = false;
            return dp[sta];
        }
        for(int i = sta + 1; i < n && i <= Math.min(n-1, sta + nums[sta]); i += 1){
            if (helper(i, nums, dp)){
                rslt = true;
                break;
            }
        }
        dp[sta] = rslt;
        return dp[sta];
    }
}