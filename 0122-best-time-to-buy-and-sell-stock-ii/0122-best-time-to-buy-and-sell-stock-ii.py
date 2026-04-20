class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        i, n = 0, len(prices)
        valley,peak,maxpft = prices[0],prices[0],0
        while i < n - 1:
            while i < n - 1 and prices[i] >= prices[i+1]:
                i += 1
            
            valley = prices[i]
            while i < n - 1 and prices[i] <= prices[i+1]:
                i += 1
            peak = prices[i]

            maxpft += (peak - valley)
        return maxpft
        

        