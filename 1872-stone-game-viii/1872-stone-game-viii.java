class Solution {
    public int stoneGameVIII(int[] stones) {
        int n = stones.length;
        int[] pfxsum = new int[n];
        pfxsum[0] = stones[0];
        for(int i = 1; i < n; i++){
            pfxsum[i] += stones[i] + pfxsum[i-1];
        }   

        int best = pfxsum[n-1];
        for(int i = n - 2; i >= 1; i--){
            best = Math.max(best, pfxsum[i] - best);
        } 
        return best;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna