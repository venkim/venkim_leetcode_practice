class Solution:
    def findPermutationDifference(self, s: str, t: str) -> int:
        smlist = defaultdict(list)
        tmlist = defaultdict(list)

        for idx,chq in enumerate(list(s)):
            smlist[chq].append(idx)
        
        for idx,chq in enumerate(list(t)):
            tmlist[chq].append(idx)

        rslt = 0
        for chq in smlist.keys():
            n = len( smlist[chq] )
            for i in range(n):
                diff = abs( smlist[chq][i] - tmlist[chq][i])
                rslt += diff

        return rslt    
        

        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna