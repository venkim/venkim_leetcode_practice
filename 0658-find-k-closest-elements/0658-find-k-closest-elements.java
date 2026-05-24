class Solution {
    int[] arr;
    int n, k, x;
    // 0 1 2 3 4 5 (six size)
    // k = 2 means you can only go up 4 i.e., n - k
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        this.n = arr.length;
        this.k = k;
        this.x = x;
        this.arr = arr;

        int lo = 0, hi = n-k-1, rslt = 0;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            int fdiff = x - arr[mid];
            int ndiff = arr[mid+k] - x;
            if (fdiff <= ndiff){
                hi = mid - 1;
            } else {
                rslt = mid + 1;
                lo = mid + 1;
            }
        }

        List<Integer> t = new ArrayList<>();
        for(int i = rslt ; i < rslt + k; i++){
            t.add( arr[i] );
        }
        return t;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna