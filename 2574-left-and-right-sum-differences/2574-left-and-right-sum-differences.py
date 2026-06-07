class Solution:
    def leftRightDifference(self, nums: List[int]) -> List[int]:
        n = len(nums)
        rslt = [0]*n

        for i in range(1,n,1):
            rslt[i] = rslt[i-1] + nums[i-1]
        
        rgtsum = 0
        for i in range(n-1, -1, -1):
            rslt[i] = abs(rslt[i] - rgtsum)
            rgtsum += nums[i]
        
        return rslt

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna