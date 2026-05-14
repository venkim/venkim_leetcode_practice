class Solution {
    public int maxProfit(int[] prices) {
        int rslt = 0, n = prices.length;
        for(int i = 1; i < n; i++){
            rslt += Math.max(0, prices[i] - prices[i-1]);
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna