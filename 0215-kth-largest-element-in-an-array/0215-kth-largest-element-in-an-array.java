class Solution {
    public int findKthLargest(int[] a, int k) {
        int n = a.length;
        hoareSelect(a, 0, n - 1, n-k);
        return a[n-k];
    }
    private void hoareSelect(int[] a, int lo, int hi, int rank){
        while (true){
            int pvtidx = partition(a, lo, hi);
            if (pvtidx == rank){
                return;
            } else if (pvtidx < rank){
                lo = 1 + pvtidx;
            } else {
                hi = pvtidx - 1;
            }
        }
    }
    private int partition(int[] a, int lo, int hi){
        int rndidx = lo + (int)( (hi - lo)*Math.random() );
        int elem = a[rndidx];

        swap(a, rndidx, hi);
        int slow = lo;
        for(int fast = lo; fast < hi; fast++){
            if (a[fast] < elem){
                swap(a, fast, slow);
                slow += 1;
            }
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