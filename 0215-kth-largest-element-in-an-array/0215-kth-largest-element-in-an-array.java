class Solution {
    public int findKthLargest(int[] nums, int k) {
        int[] a = nums;
        int n = a.length;

        hoareselect(a, 0, n-1, n-k);
        return a[n-k];
    }
    private void hoareselect(int[] a, int lo, int hi, int u){
        while (true){
            int  pvtidx = partition(a, lo,  hi);
            if (pvtidx == u){
                return;
            } else if (pvtidx < u){
                lo = 1 + pvtidx;
            } else {
                hi = pvtidx - 1;
            }
        }
    }
    private int partition(int[] a, int lo, int hi){
        int rndidx = lo + (int)( (hi -lo) * Math.random());
        int elem = a[rndidx];
        swap(a, rndidx, hi);
        int fast = lo, slow = lo;
        while (fast < hi){
            if (a[fast] < elem){
                swap(a, slow, fast);
                slow += 1;  
            }
            fast += 1;
        }
        swap(a, slow, hi);
        return slow;
    }
    private void swap(int[] a, int u, int v){
        int t = a[u];
        a[u] = a[v];
        a[v] = t;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna