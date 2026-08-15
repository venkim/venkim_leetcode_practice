class Solution:
    def missingInteger(self, nums: List[int]) -> int:
        total = nums[0]
        for u, v in pairwise(nums):
            if v == u + 1:
                total += v
            else:
                break
        
        numset = set(nums)
        while total in numset:
            total += 1
        return total

        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna