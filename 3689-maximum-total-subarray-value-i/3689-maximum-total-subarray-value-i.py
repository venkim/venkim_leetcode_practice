class Solution:
    def maxTotalValue(self, nums: List[int], k: int) -> int:
        mn, mx = float("inf"), float("-inf")
        for x in nums:
            mn = min(mn, x)
            mx = max(mx, x)
        return k *(mx - mn)
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna