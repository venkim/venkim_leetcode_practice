class Solution {
    public int findMin(int[] a) {
        int n = a.length;
        if (n == 1) return a[0];

        int lo = 0, hi = n-1;
        if (a[lo] < a[hi]) return a[lo];
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (a[mid+1] < a[mid]){
                return a[mid+1];
            }
            if (a[mid-1] > a[mid]){
                return a[mid];
            }
            if (a[lo] < a[mid]){
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna