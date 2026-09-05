class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int n = nums.length;
        int[] maxlft = new int[n];
        maxlft[0] = nums[0];
        for(int i = 1; i < n; i++){
            maxlft[i] = Math.max(maxlft[i-1], nums[i]);
        }
        int[] minrgt = new int[n];
        minrgt[n-1] = nums[n-1];
        for(int i = n-2; i >= 0; i--){
            minrgt[i] = Math.min(minrgt[i+1], nums[i]);
        }

        for(int i = 0; i < n; i++){
            int sval = maxlft[i] - minrgt[i];
            if (sval <= k)
                return i;
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna