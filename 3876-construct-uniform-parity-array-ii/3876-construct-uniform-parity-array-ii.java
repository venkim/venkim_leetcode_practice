class Solution {
    public boolean uniformArray(int[] nums1) {
        int oddcount = 0, evencount = 0, n = nums1.length;
        int minelem = Integer.MAX_VALUE;
        for(int x: nums1){
            if (x % 2 == 0){
                evencount += 1;
            } else {
                oddcount += 1;
            }
            minelem = Math.min(minelem, x);
        }
        boolean isevenpossible = (evencount == n);
        boolean isoddpossible = false;
        if (minelem % 2 == 1){
            isoddpossible = true;
        }
        return isoddpossible || isevenpossible;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna