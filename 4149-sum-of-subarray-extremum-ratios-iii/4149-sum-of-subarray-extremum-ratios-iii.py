class Solution:
    def extremumRatioSum(self, nums: list[int]) -> int:
        n = len(nums)

        total = 0
        count = 1
        for i in range(1, n):
            if nums[i] == nums[i-1]:
                count += 1
            else:
                total += count * (count + 1) // 2
                count = 1

        total += count * (1 + count) // 2

        return total
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna