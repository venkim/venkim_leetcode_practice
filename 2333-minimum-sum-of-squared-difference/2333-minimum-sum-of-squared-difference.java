class Solution {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        // keep frequency of differences
        // does not matter which one you decrease so k1 + k2 is fine.
        // also decreasing the highest differences makes the -- sum more minimum
        // keep track of maxdiff - that can only be upto 10^5 - i.e., 100_000
        int n = nums1.length;
        long[] frqdiff = new long[100_001];
        long totdiff = 0;
        int maxdiff = 0;
        // since each one is close to breaking point of int - together they could break and get long
        long ksum = k1 + k2;

        for(int i = 0; i < n; i++){
            int curdiff = Math.abs(nums1[i] - nums2[i]);
            frqdiff[curdiff] += 1;
            maxdiff = Math.max(maxdiff, curdiff);
            totdiff += curdiff;
        }

        if (totdiff <= ksum) return 0;

        // start from maxdiff and try to reduce the sums
        for(int d  = maxdiff; d > 0 ; d--){
            if (frqdiff[d] >= ksum){
                frqdiff[d] -= ksum;
                frqdiff[d-1] += ksum;
                ksum = 0;
                break;
            } else {
                ksum -= frqdiff[d];
                frqdiff[d-1] += frqdiff[d];
                frqdiff[d] = 0;
            }
        }

        long minsumsq = 0;
        for(int d = maxdiff; d > 0; d -= 1){
            minsumsq += 1l*d*d * frqdiff[d];
        }
        return minsumsq;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna