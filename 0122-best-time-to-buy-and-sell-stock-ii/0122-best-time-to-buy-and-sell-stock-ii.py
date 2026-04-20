class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        # valley and peak
        idx, n  = 0, len(prices)
        maxpft, peak, valley = 0, 0, 0

        while idx < n - 1:
            while (idx < n -1 and prices[idx] >= prices[idx+1]):
                idx += 1
            valley = prices[idx]

            while (idx < n-1 and prices[idx] <= prices[idx+1]):
                idx += 1
            peak = prices[idx]

            maxpft += (peak - valley)

        return maxpft


        