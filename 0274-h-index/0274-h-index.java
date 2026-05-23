class Solution {
    public int hIndex(int[] citations) {
        Arrays.sort(citations);
        int[] cits = citations;
        int n = cits.length;
        if (n == 1){
            if (cits[0] >= 1) return 1;
            return 0;
        }
        int lo = 0, hi = n-1, rslt = 0;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            int numcits = cits[mid];
            int numpapers = n - mid;
            if (numcits >= numpapers){
                // you can have more papers;
                // lower the mid - more papers
                hi = mid - 1;
                rslt = numpapers;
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