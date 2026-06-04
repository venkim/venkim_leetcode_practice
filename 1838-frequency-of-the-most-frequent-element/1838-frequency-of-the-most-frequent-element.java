class Solution {
    public int maxFrequency(int[] a, int k) {
        int n = a.length;
        Arrays.sort(a);
        long cursum = 0;
        int maxlen = 0, lft = 0;
        for(int rgt = 0; rgt < n; rgt += 1){
            int elem = a[rgt];
            cursum += elem;
            int winlen = rgt - lft + 1;
            if (lft <= rgt && 1l*winlen * elem - cursum > k){
                int rolloff = a[lft++];
                cursum -= rolloff;
                winlen = rgt - lft + 1;
            }
            maxlen = Math.max(winlen, maxlen);
        }
        return maxlen;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna