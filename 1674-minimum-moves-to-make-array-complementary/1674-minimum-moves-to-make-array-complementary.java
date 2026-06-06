class Solution {
    public int minMoves(int[] a, int limit) {
        int[] frq = new int[2*limit + 2];
        int n = a.length;
        for(int i = 0; i < n/2; i += 1){
            int mn = Math.min(a[i], a[n-1-i]);
            int mx = Math.max(a[i], a[n-1-i]);

            frq[2] += 2;  // change both min and max
            frq[1 + mn] -= 1;
            frq[mn + mx] -= 1;
            frq[1 + mn + mx] += 1;
            frq[mx + limit + 1] += 1; 
        }
        
        int rslt = Integer.MAX_VALUE, curmoves = 0;
        for(int i = 2; i <= 2*limit; i++){
            curmoves += frq[i];
            rslt = Math.min(rslt, curmoves);
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna