class Solution:
    def thirdMax(self, nums: List[int]) -> int:
        fstmax, scdmax, thdmax = float("-inf"), float("-inf"), float("-inf")
        minval = float("-inf")
        count = 0
        for elem in nums:
            if (elem == fstmax or elem == scdmax or elem == thdmax):
                continue
            if (elem > fstmax):
                thdmax = scdmax
                scdmax = fstmax
                fstmax = elem
                count += 1
            elif elem > scdmax:
                thdmax = scdmax
                scdmax = elem
                count += 1
            elif elem > thdmax:
                thdmax = elem
                count += 1
        #print("fstmax = " + str(fstmax))
        #print("scdmax = " + str(scdmax))
        #print("thdmax = " + str(thdmax))
        if count > 2:
            return thdmax
        return fstmax
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna