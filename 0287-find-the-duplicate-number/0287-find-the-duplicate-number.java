class Solution {
    public int findDuplicate(int[] nums) {
        int lo = 1, hi = nums.length - 1;
        int rslt = hi;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (cntlessEqual(mid, nums) > mid){
                rslt = mid;
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return rslt;
    }
    private int cntlessEqual(int u, int[] a){
        int res = 0;
        for(int i = 0; i < a.length; i++){
            if (a[i] <= u){
                res += 1;
            }
        }
        return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna