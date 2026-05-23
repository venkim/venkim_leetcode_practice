class Solution {
    public int hIndex(int[] cits) {
        int n = cits.length;
        int[] frq = new int[1+n];
        // counting sort
        for(int i = 0; i < n; i++){
            int idx = Math.min(n, cits[i]);
            frq[idx] += 1;
        }

        int h = n; // assume all papers have higher
        int sum = 0; 
        for(h = n; h >= sum; h--){
            sum += frq[h];
        }
        return h + 1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna