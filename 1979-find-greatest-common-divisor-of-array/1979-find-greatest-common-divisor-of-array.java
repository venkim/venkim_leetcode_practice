class Solution {
    public int findGCD(int[] nums) {
        int n = nums.length, minval = nums[0],maxval = nums[0];
        for(int x: nums){
            minval = Math.min(minval, x);
            maxval = Math.max(maxval, x);
        }
        return gcd(minval, maxval);
    }
    private int gcd(int u, int v){
        if (u == 0) return v;
        return gcd(v % u, u);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna