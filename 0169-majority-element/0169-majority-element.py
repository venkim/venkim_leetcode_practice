class Solution:
    def majorityElement(self, nums: List[int]) -> int:
        rslt = nums[0]
        candcount = 1
        n = len(nums)
        for idx in range(1, n):
            val = nums[idx]
            if val == rslt:
                candcount += 1
            else:
                candcount -= 1
                if candcount == 0:
                    rslt = val
                    candcount = 1
        return rslt


# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna