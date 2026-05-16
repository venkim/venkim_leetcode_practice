class Solution {
    public int findMin(int[] nums) {
        int n = nums.length;
        if (n == 1) return nums[0];
        int[] a = nums;
        int lo = 0, hi = n-1;
        if (a[lo] < a[hi]){
            return a[lo];
        }
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (mid + 1 < n && a[mid] > a[mid+1]){
                return a[mid+1];
            } else if (mid > 0 && a[mid-1] > a[mid]){
                return a[mid];
            } else if (a[mid] < a[hi]){
                hi = mid;
            } else if (a[mid] > a[hi]){
                lo = mid + 1;
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna