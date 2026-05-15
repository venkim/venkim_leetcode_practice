class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        int lo = 0, hi = n - 1;
        int rslt = nums[lo];
        while (lo <= hi){
            if (nums[lo] < nums[hi]){
                rslt = Math.min(rslt, nums[lo]);
                break;
            }
            int mid = lo + (hi - lo)/2;
            rslt = Math.min(rslt, nums[mid]);
            if (nums[lo] <= nums[mid]){
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna