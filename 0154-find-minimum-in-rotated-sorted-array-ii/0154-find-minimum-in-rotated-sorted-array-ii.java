class Solution {
    public int findMin(int[] a) {
        int n = a.length;
        int[] nums = a;
        int lo = 0, hi = n - 1;
        while (lo < hi){
            int mid = lo + (hi - lo)/2;
            if (nums[mid] < nums[hi]){
                hi = mid;
            } else if (nums[mid] > nums[hi]){
                lo = mid + 1;
            } else {
                hi -= 1;
            }
        }
        return nums[lo];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna