class Solution:
    def searchInsert(self, nums: list[int], target: int) -> int:
        n = len(nums)
        lo, hi, rslt = 0, n-1, n
        if target < nums[0]:
            return 0
        if target > nums[n-1]:
            return n
        while lo <= hi:
            mid = lo + (hi - lo)//2
            if nums[mid] == target:
                rslt = mid
                break
            elif nums[mid] < target:
                rslt = mid + 1
                lo = mid + 1
            else:
                hi = mid - 1
        return rslt
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna