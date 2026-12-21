class Solution:
    def subArrayRanges(self, nums: list[int]) -> int:
        n, rslt = len(nums), 0
        dq = deque()

        for rgt in range(n+1):
            # what is the contribution of this element to the result
            while dq and (rgt == n or nums[ dq[-1] ] <= nums[rgt]):
                mid = dq.pop()
                lft = -1
                if dq:
                    lft = dq[-1]
                rslt += nums[mid] * (mid - lft) * (rgt - mid)
            dq.append( rgt )

        dq.clear()
        for rgt in range(n+1):
            # what is the net negative contribution of this element (-ve)
            while dq and (rgt == n or nums[ dq[-1] ] >= nums[rgt]):
                mid = dq.pop()
                lft = -1
                if dq:
                    lft = dq[-1]
                rslt -= nums[mid] * (mid - lft) * (rgt - mid)
            dq.append( rgt )

        return rslt



# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna