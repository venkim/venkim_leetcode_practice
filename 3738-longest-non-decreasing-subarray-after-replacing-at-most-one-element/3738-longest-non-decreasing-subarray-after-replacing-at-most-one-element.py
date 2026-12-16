class Solution:
    def longestSubarray(self, nums: List[int]) -> int:
        n = len(nums)
        lft,rgt = [1]*n, [1]*n
        for i in range(1,n):
            if nums[i-1] <= nums[i]:
                lft[i] = lft[i-1] + 1
            
        for i in range(n-2, -1, -1):
            if nums[i] <= nums[i+1]:
                rgt[i] = rgt[i+1] + 1
        
        rslt = min(n, max(lft) + 1)
        for i in range(1, n-1):
            if nums[i-1] <= nums[i+1]:
                rslt = max(rslt, lft[i-1] + 1 + rgt[i+1])
        return rslt
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna