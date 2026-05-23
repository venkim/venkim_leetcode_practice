class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] cits = citations;
        int[] frq = new int[n+1];
        for(int i = 0; i < n; i++){
            int elem = cits[i];
            int modidx = elem;
            if (elem > n){
                modidx = n;
            }
            frq[modidx] += 1;
        }

        // now we have a frq array of how many citations there
        // are at each point
        int idx = n;
        for(int s = frq[n]; idx > s; s += frq[idx]){
            idx -= 1;
        }
        return idx;

        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna