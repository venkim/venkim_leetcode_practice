class Solution:
    def singleNumber(self, nums: List[int]) -> int:
        mask = 0
        for x in nums:
            mask = mask ^ x
        return mask

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna