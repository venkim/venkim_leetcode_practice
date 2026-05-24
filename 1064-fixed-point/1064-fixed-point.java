class Solution {
    public int fixedPoint(int[] arr) {
       int lo = 0,n = arr.length, hi = n - 1;
       int rslt = -1;
       while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (arr[mid] == mid){
                rslt = mid;
                hi = mid - 1;
            } else if (mid < arr[mid]){
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna