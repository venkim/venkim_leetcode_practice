class Solution {
    public boolean isGood(int[] nums) {
        int n = nums.length;
        int[] frq = new int[n];
        for(int x: nums){
            if (x >= n) 
                return false;
            frq[x] += 1;
            if (x < n-1 && frq[x] > 1)
                return false;
            if (x == n-1 && frq[x] > 2)
                return false;
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna