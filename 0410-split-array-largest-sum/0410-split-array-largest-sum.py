class Solution:
    def splitArray(self, nums: List[int], k: int) -> int:
        lo, hi = 0, 0
        for x in nums:
            lo = max(lo, x)
            hi += x
        
        rslt = float('inf')
        while lo <= hi:
            mid = lo + (hi - lo)//2
            nparts = self.getParts(mid, nums)
            if nparts <= k:
                hi = mid - 1
                rslt = mid
            else:
                lo = mid + 1
        
        return rslt
    def getParts(self, val:int, nums:List[int]) -> int:
        nparts = 1
        cursum = 0
        for elem in nums:
            cursum += elem
            if cursum > val:
                nparts += 1
                cursum = elem
        
        return nparts


        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna