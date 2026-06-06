class Solution {
    public int hIndex(int[] cits) {
        int n = cits.length;
        Arrays.sort(cits);
        int lo = 0, hi = n-1, rslt = 0;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            int numpapers = n - mid;    // these are the papers with high
            if (cits[mid] >= numpapers){
                // can we go up - i.e., more papers 
                hi = mid - 1;
                rslt = numpapers;   // that is the number of papers
                // can we get a higher number of papers ??
            } else {
                lo = mid + 1;
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna