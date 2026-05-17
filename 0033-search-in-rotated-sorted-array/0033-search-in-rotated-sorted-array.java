class Solution {
    public int search(int[] a, int target) {
        int n = a.length;
        int lo = 0, hi = n-1;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (a[mid] == target){
                return mid;
            } else if (a[mid] < a[hi]){
                if (a[mid] < target && target <= a[hi]){
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            } else {
                if (a[lo] <= target && target < a[mid]){
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna