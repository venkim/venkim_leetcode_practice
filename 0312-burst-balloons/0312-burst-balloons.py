class Solution:
    def maxCoins(self, nums: List[int]) -> int:
        n = len(nums)
        a = [0] * (2+n)
        a[0] = 1
        a[n+1] = 1
        for i in range(n):
            a[i+1] = nums[i]
        alen = len(a)
        
        @lru_cache(None)    # memoization
        def dp(lft, rgt):
            if rgt - lft < 0:
                return 0
            rslt = 0
            for i in range(lft, rgt + 1):
                gain = a[lft - 1] * a[i] * a[rgt + 1]
                remaining = dp(lft , i - 1) + dp(i+1, rgt)
                rslt = max(rslt, gain + remaining)
            return rslt
        return dp(1, n)

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna