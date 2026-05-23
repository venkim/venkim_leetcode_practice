class Solution {
    public int hIndex(int[] cits) {
        int n = cits.length;
        int rslt = 0, lo = 0, hi = n -1;
        Arrays.sort(cits);
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            int numpapers = n - mid;
            if (cits[mid] >= numpapers){
                rslt = numpapers;
                hi = mid - 1;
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