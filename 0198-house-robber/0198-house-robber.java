class Solution {
    int n;
    int[] nums;
    public int rob(int[] nums) {
        this.nums = nums;
        this.n = nums.length;
        Integer[] dp = new Integer[n+1];

        return helper(0, dp);
    }
    private int helper(int idx, Integer[] dp){
        if (idx >= n){
            return 0;
        }
        if (dp[idx] != null){
            return dp[idx];
        }
        int notake = helper(idx + 1, dp);
        int take = nums[idx] + helper(idx + 2, dp);
        dp[idx] = Math.max(take, notake);
        return dp[idx];
    }
}