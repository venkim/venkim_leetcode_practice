class Solution:
    def maxSumMinProduct(self, nums: list[int]) -> int:
        MOD = (10**9 + 7)
        n = len(nums)

        #prefix sum - sum of nums[0:i]
        pfxsum = [0] * (1+n)
        for ix,val in enumerate(nums):
            pfxsum[ix+1] = pfxsum[ix] + val

        stk = []
        rslt = 0
        for ix in range(1+n):
            cur = 0
            if ix < n:
                cur = nums[ix]

            while stk and nums[ stk[-1] ] >= cur:
                mid = stk.pop()

                lft = 0
                if stk:
                    lft = stk[-1] + 1
                total = pfxsum[ix] - pfxsum[lft]
                rslt = max(rslt, total * nums[mid])
            
            stk.append(ix)  
        return rslt % MOD



# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna