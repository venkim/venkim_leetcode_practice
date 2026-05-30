class Solution {
    public int numWays(int n, int k) {
        if (n == 1) return k;
        int twopostback = k;    // number of ways to paint up to 2 posts back
        int onepostback = k*k;    // previous one can also be k choices - numways = k*k
        int curr = 0;

        for(int i = 2 ; i < n; i++){
            curr = (k-1) * (twopostback + onepostback);  // third one not same color so k-1
            twopostback = onepostback;
            onepostback = curr;
        }
        return onepostback;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna