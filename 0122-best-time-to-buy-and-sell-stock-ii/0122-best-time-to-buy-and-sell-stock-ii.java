class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int maxpft = 0;
        for(int i = 1; i < n; i++){
            maxpft += Math.max(0, prices[i] - prices[i-1]);
        }
        return maxpft;
    }
}