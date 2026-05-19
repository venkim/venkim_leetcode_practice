class Solution {
    public int maxDistance(int[] colors) {
        int n = colors.length;
        int lo = 0, hi = n - 1, rslt = 0;
        while (lo <= hi){
            if (colors[lo] != colors[hi]){
                rslt = Math.max(rslt, Math.abs(hi - lo));
                break;
            } else {
                hi -= 1;
            }
        }

        lo = 0;
        hi = n-1;
        while (lo <= hi){
            if (colors[lo] != colors[hi]){
                rslt = Math.max(rslt, Math.abs(hi - lo));
                break;
            } else {
                lo += 1;
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna