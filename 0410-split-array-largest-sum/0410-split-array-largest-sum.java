class Solution {
    Integer[][] dp = new Integer[1001][51];
    public int splitArray(int[] nums, int k) {
        int n = nums.length;
        int[] pfxsum = new int[1+n];

        for(int i = 0; i < n; i++){
            pfxsum[i+1] = pfxsum[i] + nums[i];
        }
        return getMinLargestSplitSum(pfxsum, 0, k);
    }
    private int getMinLargestSplitSum(int[] pfxsum, int curridx, int subArrayCount){
        int n = pfxsum.length - 1;
        if (dp[curridx][subArrayCount] != null){
            return dp[curridx][subArrayCount];
        }

        if (subArrayCount == 1){
            return dp[curridx][subArrayCount] = pfxsum[n] - pfxsum[curridx];
        }
        int minLargestSplitSum = Integer.MAX_VALUE;
        for(int i = curridx; i <= n - subArrayCount; i++){
            int firstSplitSum = pfxsum[i+1] - pfxsum[curridx];
        
            int largestSplitSum = Math.max(firstSplitSum, getMinLargestSplitSum(pfxsum, i+1, subArrayCount - 1));
            minLargestSplitSum = Math.min(minLargestSplitSum, largestSplitSum);
            if (firstSplitSum >= minLargestSplitSum){
                break;
            }
        }
        return dp[curridx][subArrayCount] = minLargestSplitSum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna