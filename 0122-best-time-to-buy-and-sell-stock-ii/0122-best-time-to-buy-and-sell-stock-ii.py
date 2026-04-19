class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        cashonhand, debtonhand = 0, 0
        n = len(prices)
        if (n < 2):
            return 0
        debtonhand = -prices[0]
        for i in range(1, n):
            cashonhand = max(cashonhand, prices[i] + debtonhand)
            debtonhand = max(debtonhand, cashonhand - prices[i])
        
        return max(cashonhand, debtonhand)
        
        