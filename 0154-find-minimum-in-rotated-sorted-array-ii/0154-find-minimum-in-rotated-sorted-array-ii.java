class Solution {
    public int findMin(int[] nums) {
        int[] a = nums;
        int n = a.length;
        int lo = 0, hi = n-1;
        while (lo < hi){
            int mid = lo + (hi - lo)/2;
            if (a[mid] < a[hi]){
                hi = mid;
            } else if (a[mid] > a[hi]){
                lo = mid + 1;
            } else {
                hi -= 1;
            }
        }
        return a[lo];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna