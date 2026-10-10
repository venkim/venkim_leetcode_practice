class Solution {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        long minsumsq = 0;
        // maintain of frequency of all the diffs 
        long[] frqdiff = new long[100_001];
        int n = nums1.length;
        long  totaldiff = 0;
        int maxdiff = 0;
        for(int i = 0; i < n; i++){
            int curdiff = Math.abs(nums1[i] - nums2[i]);
            if (curdiff > 0){
                frqdiff[ curdiff ] += 1;
                maxdiff = Math.max(maxdiff, curdiff);
                totaldiff += curdiff;
            }
        }

        // now that we have frquency of all differences 
        // and we know max ammt of diff is 100001
        // sanity check to make sure all diffs can be zeroed out
        int ksum = k1 + k2;
        if (totaldiff <= ksum)
            return 0;

        // take each diff 
        // and if frqdiff of that i is greater than ksum 
        for(int i = maxdiff; i > 0 && ksum > 0; i--){
            System.out.println("i diff is " + i + " frq of that is " + frqdiff[i]);
            if (frqdiff[i] >= ksum){
                frqdiff[i] -= ksum;
                frqdiff[i-1] += ksum;
                ksum = 0;
            } else {
                frqdiff[i-1] += frqdiff[i];
                ksum -= frqdiff[i];
                frqdiff[i] = 0;
            }
        }

        for(int i = 0;i <= maxdiff; i++){
            if (frqdiff[i] > 0){
                minsumsq += (long)(i*1l * i) * 1l*frqdiff[i];
            }
        }
        return minsumsq;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna