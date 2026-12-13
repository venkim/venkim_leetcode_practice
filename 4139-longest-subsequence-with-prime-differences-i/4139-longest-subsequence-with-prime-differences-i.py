class Solution:
    def longestGoodSubsequence(self, nums: list[int]) -> int:
        rslt = 0
        n = len(nums)
        if n % 2 == 1:
            rslt = n // 2 + 1
        else:
            rslt = n // 2
        return rslt
            

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna