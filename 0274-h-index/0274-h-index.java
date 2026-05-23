class Solution {
    public int hIndex(int[] citations) {
        Arrays.sort(citations);
        int n = citations.length, rslt = 0;
        int lo = 0, hi = n -1;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            int numpapers = n - mid;
            if (citations[mid] >= numpapers){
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