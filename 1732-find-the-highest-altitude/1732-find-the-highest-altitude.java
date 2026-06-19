class Solution {
    public int largestAltitude(int[] gain) {
        int rslt = 0;
        int sumalt = 0;
        for(int x : gain){
            sumalt += x;
            rslt = Math.max(rslt, sumalt);
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna