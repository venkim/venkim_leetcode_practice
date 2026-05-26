class Solution {
    public int maxFrequency(int[] a, int k) {
        Arrays.sort(a);
        long cursum = 0;
        int n = a.length;
        int winlen = 0, maxlen = 0, lft = 0, rgt = 0;
        for(rgt = 0; rgt < n; rgt++){
            cursum += a[rgt];
            winlen = rgt - lft + 1;
            if (lft <= rgt && 1l*winlen * a[rgt] - cursum > k){
                int rolloff = a[lft++];
                cursum -= rolloff;
                winlen = rgt - lft + 1;
            }
            winlen = rgt - lft + 1;
            maxlen = Math.max(winlen, maxlen);
        }
        return maxlen;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna