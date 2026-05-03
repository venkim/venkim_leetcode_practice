class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int minprice = prices[0];
        int maxpft = 0;
        for(int i = 1; i < n; i++){
            if (prices[i] >= minprice){
                maxpft = Math.max(maxpft, prices[i] - minprice);
            } else {
                minprice = prices[i];
            }
        }
        return maxpft;
    }
}