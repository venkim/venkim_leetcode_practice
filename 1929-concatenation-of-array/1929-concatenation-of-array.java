class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] rslt = new int[2*n];
        for(int i  = 0; i < rslt.length; i++){
            rslt[i] = nums[i % n];
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna