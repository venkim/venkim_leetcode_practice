class Solution {
    public int hIndex(int[] cits) {
        Arrays.sort(cits);
        int n = cits.length;
        int lo = 0, hi = n - 1, rslt = 0;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            int numpapers = n - mid;
            if (cits[mid] >= numpapers){
                // increase the number of papers - that will happen
                // when mid goes down - so push hi down to push mid down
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