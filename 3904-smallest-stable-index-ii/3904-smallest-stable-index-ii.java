class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n = nums.length;
        int maxsofar = nums[0];
        
        int[] minrgt = new int[n];
        minrgt[n-1] = nums[n-1];
        for(int i = n-2; i >= 0; i--)
            minrgt[i] = Math.min(nums[i], minrgt[i+1]);
        
        for(int i = 0; i < n; i++){
            maxsofar = Math.max(maxsofar, nums[i]);
            int stval = maxsofar - minrgt[i];
            if (stval <= k) return i;
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna