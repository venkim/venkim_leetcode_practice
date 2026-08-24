class Solution:
    def stoneGameVIII(self, stones: List[int]) -> int:
        n = len(stones)
        pfxsum = stones.copy()
        for i in range(1,n):
            pfxsum[i] += pfxsum[i-1]
        best = pfxsum[n-1]
        for i in range(n-2,0,-1):
            best = max(best, pfxsum[i] - best)
        return best


# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna