class Solution {
    int k, n;
    int[] a;
    public int splitArray(int[] nums, int k) {
        a = nums;
        this.k = k;
        this.n = a.length;
        int lo = 0, hi = 0;
        for(int x: a){
            lo = Math.max(lo, x);
            hi += x;
        }
        int rslt = hi;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (isPossible2Split(a, mid)){
                hi = mid - 1;
                rslt = mid;
            } else {
                lo = mid + 1;
            }
        }
        return rslt;
    }
    private boolean isPossible2Split(int[] a, int tgt){
        int numparts = 1;
        int currsum = a[0];
        for(int i = 1; i < n; i++){
            if (currsum + a[i] > tgt){
                numparts += 1;
                currsum = a[i];
            } else {
                currsum += a[i];
            }
        }
        if (numparts <= k){
            return true;
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna