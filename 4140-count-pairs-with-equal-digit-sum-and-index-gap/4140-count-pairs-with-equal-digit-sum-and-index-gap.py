class Solution:
    def countPairs(self, nums: list[int], d: int) -> int:
        n = len(nums)
        digitsum = []
        for x in nums:
            sum = self.getsum(x)
            digitsum.append(sum)
        
        rslt = 0
        summap = defaultdict(int)
        for idx in range(d,n,1):
            summap[digitsum[idx - d]] += 1
            rslt += summap[ digitsum[idx] ]
        return rslt

    def getsum(self, x: int)-> int:
        rslt = 0
        while x > 0:
            rslt += (x % 10)
            x = x // 10
        return rslt

        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna