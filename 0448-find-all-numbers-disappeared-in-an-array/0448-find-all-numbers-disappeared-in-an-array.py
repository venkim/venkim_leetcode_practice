class Solution:
    def findDisappearedNumbers(self, nums: list[int]) -> list[int]:
        rslt = []
        # essentially take the abs number and get the index corresponding
        # and turn it to neg
        for x in nums:
            corridx = abs(x) - 1
            if nums[corridx] > 0:
                nums[corridx] *= -1

        n = len(nums)
        for i in range(1, 1+n):
            idx = i - 1
            if nums[idx] > 0:
                rslt.append(i)

        return rslt

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna