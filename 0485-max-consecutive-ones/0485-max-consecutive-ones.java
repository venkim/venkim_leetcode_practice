class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;
        int  rgt = 0;
        int curlen = 0, maxlen = 0;
        while (rgt < n){
            if (nums[rgt] == 1){
                curlen += 1;
                maxlen = Math.max(maxlen, curlen);
            } else {
                curlen = 0;
            }
            rgt += 1;
        }
        return maxlen;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna