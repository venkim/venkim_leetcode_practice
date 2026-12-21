class Solution:
    def subArrayRanges(self, nums: list[int]) -> int:
        n = len(nums)
        rslt = 0
        for lft in range(n):
            minval, maxval = math.inf, -math.inf
            for rgt in range(lft, n):
                maxval = max(maxval, nums[rgt])
                minval = min(minval, nums[rgt])
                rslt += (maxval - minval)
        return rslt

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna