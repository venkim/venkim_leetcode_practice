class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int[] a = nums;
        int n = nums.length;
        int maxsum = Integer.MIN_VALUE;
        int minsum = Integer.MAX_VALUE;

        int curmin = 0, curmax = 0, totsum = 0;
        for(int i = 0; i < n; i++){
            curmin = Math.min(curmin + a[i], a[i]);
            minsum = Math.min(minsum, curmin);

            curmax = Math.max(curmax + a[i], a[i]);
            maxsum = Math.max(maxsum, curmax);

            totsum += a[i];
        }

        if (maxsum > 0){
            return Math.max(maxsum, totsum - minsum);
        }
        return maxsum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna