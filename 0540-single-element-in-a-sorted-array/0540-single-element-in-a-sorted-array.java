class Solution {
    public int singleNonDuplicate(int[] a) {
        int n = a.length;
        int lo = 0, hi = n-1;
        int rslt = n-1;
        while (lo < hi){
            int mid = lo + (hi - lo)/2;
            if (mid % 2 == 0){
                if (a[mid] == a[1+mid]){
                    rslt = mid + 2;
                    lo = mid + 2;
                } else {
                    rslt = mid;
                    hi = mid;
                }
            } else {
                // means mid is ODD - meaning look at mid - 1 as EVEN
                if (a[mid-1] == a[mid]){
                    rslt = mid + 1;
                    lo = mid + 1;
                } else {
                    rslt = mid - 1;
                    hi = mid - 1;
                }
            }
        }
        return a[rslt];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna