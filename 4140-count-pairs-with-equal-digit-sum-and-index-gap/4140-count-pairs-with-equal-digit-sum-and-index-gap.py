class Solution:
    def countPairs(self, nums: list[int], d: int) -> int:
        # with constraints - the quadratic soln would not work
        # the quadratic soln - would keep a map of 
        # sum -> {all the idices} sum to all indices
        # then do a pass with (n-1)*(n-2)/2 after making sure abs(i - j) >= d
        n = len(nums)

        rslt = 0
        # keep the map of sum so far
        summap = defaultdict(int)
        for idx in range(d, n , 1):
            # idx - d becamse eligible to be considered for the summap
            # that would start from 0 (since the idx starts from d)
            summap[ self.getdigsum( nums[idx-d] )  ] += 1
            # now the digsum[idx] would be a number
            # and however many times that appeared before 
            # would be matched with this index idx
            rslt += summap[ self.getdigsum(nums[idx]) ]
        return rslt

    def getdigsum(self, x: int):
        rslt = 0
        while x > 0:
            rslt += (x % 10)
            x = x // 10
        return rslt
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna