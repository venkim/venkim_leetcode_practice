class Solution {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        long minsumsq = 0;
        int[] diffs = new int[100_001];
        long totalDiff = 0;
        long ksum = k1 + k2;
        int currdiff, n = nums1.length;
        int maxdiff = 0;
        for(int i = 0; i < n; i++){
            currdiff = Math.abs(nums1[i] - nums2[i]);
            if (currdiff > 0){
                totalDiff += currdiff;
                diffs[currdiff] += 1;
                maxdiff = Math.max(maxdiff, currdiff);
            }
        }

        // if totaldiff < ksum (k1 + k2) - we can make all zero 
        if (totalDiff <= ksum)
            return 0;

        for(int i = maxdiff; i > 0 && ksum > 0; i--){
            if (diffs[i] >= ksum){
                diffs[i] -= ksum;
                diffs[i-1] += ksum;
                ksum =0;
            } else {
                diffs[i-1] += diffs[i];
                ksum -= diffs[i];
                diffs[i] = 0;
            }
        }

        for(int i = 0; i <= maxdiff; i++){
            if (diffs[i] > 0){
                minsumsq += (long)(Math.pow( (long) i, 2)) * diffs[i];
            }
        }        
        return minsumsq;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna