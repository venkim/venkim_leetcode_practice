class Solution {
    int k, n;
    int[] a;
    public int splitArray(int[] a, int k) {
        this.a = a;
        this.n = a.length;
        this.k = k;

        int lft = 0, rgt = 0;
        for(int i = 0; i < n; i++){
            lft = Math.max(a[i], lft);
            rgt += a[i];
        }
        int rslt = Integer.MAX_VALUE;
        while (lft <= rgt){
            int midsum = lft + (rgt - lft)/2;
            int numParts = findNumParts( midsum );
            if (numParts > k){
                lft = midsum + 1;
            } else {
                rgt = midsum - 1;
                rslt = Math.min(rslt, midsum);
            }
        }
        return rslt;
    }
    private int findNumParts(int x){
        int nparts = 1;
        int runsum = 0;
        for(int i = 0; i < n; i++){
            runsum += a[i];
            if (runsum > x){
                nparts += 1;
                runsum = a[i];
            } 
        }
        return nparts;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna