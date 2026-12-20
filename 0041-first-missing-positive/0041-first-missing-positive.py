class Solution:
    def firstMissingPositive(self, nums: list[int]) -> int:
        
        idx, n = 0, len(nums)
        while idx < n:
            if nums[idx]  <= 0 or nums[idx] > n:
                idx += 1
                continue
            corridx = nums[idx] - 1
            if nums[corridx] == nums[idx]:
                idx += 1
                continue
            nums[idx],nums[corridx] = nums[corridx],nums[idx]
        
        for i in range(n):
            if nums[i] != i + 1:
                return (i+1)
        
        return 1+n

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna