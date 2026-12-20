class Solution:
    def singleNumber(self, nums: List[int]) -> int:
        nodups = []
        for x in nums:
            if x in nodups:
                nodups.remove(x)
            else:
                nodups.append(x)
        return nodups.pop()

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna