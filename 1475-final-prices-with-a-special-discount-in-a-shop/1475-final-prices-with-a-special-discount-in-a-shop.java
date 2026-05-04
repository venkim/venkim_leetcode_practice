class Solution {
    public int[] finalPrices(int[] prices) {
        Stack<Integer> stk = new Stack<>();
        int n = prices.length;
        for(int i = 0; i < n; i++){
            int curr = prices[i];
            // found a curr that is lower than last element in stack
            while (!stk.isEmpty() && prices[ stk.peek() ] >= curr){
                prices[stk.peek()] -= curr;
                stk.pop();
            }
            stk.push(i);
        }
        return prices;
    }
}