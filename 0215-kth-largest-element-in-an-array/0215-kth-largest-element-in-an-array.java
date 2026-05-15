class Solution {
    public int findKthLargest(int[] a, int k) {
        int n = a.length;
        int lo = 0, hi = n -1;
        while (true){
            int pvtidx = partition(a, lo, hi);
            if (pvtidx == n-k){
                return a[n-k];
            } else if (pvtidx < n - k){
                lo = pvtidx + 1 ;
            } else {
                hi = pvtidx - 1;
            }
        }
    }
    private int partition(int[] a, int lo, int hi){
        if (lo >= hi) 
            return lo; 
        
        int pvtidx = lo + (int)( (hi -lo)*Math.random() );
        int pvtval = a[pvtidx];

        int slow = lo, fast = lo;
        swap(a, pvtidx, hi);
        while (fast < hi){
            if (a[fast] < pvtval){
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