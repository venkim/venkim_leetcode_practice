class Solution {
    public int maxFrequency(int[] a, int k) {
        Arrays.sort(a);
        long cursum = 0;
        int n = a.length, rgt = 0, lft = 0, maxfrq = 1;
        // elements are in sorted order
        for(rgt = 0; rgt < n; rgt++){
            int curelem = a[rgt];
            cursum += curelem;
            // can we make this curelem the most frequent element
            // cursum is always increasing - if we give k to cursum 
            // to increase the sum
            int winlen = (rgt - lft + 1);
            // winlen * curelem is maxsum if we add k to cursum to get that
            // i.e., every element in the window (total incr k)
            while (lft <= rgt && 1l*winlen * curelem - cursum > k){
                // now we are rolling off lft 
                cursum -= a[lft++];
                winlen = rgt - lft + 1;
            }
            winlen = rgt - lft + 1;
            maxfrq = Math.max(maxfrq, winlen);
        }
        return maxfrq;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna