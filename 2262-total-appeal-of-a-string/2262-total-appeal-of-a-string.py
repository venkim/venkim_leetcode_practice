class Solution:
    def appealSum(self, s: str) -> int:
        seen = [-1]*26
        # curr stands for the strings up to that previous point
        # when you are at position idx, 
        # that character contributes (idx - seen[i]) -- the individual chars
        # but it also contributes to all strings before it 
        # that is the reason you do the rslt += curr
        # because in addition to contributing curr it also contributes the (idx - seen[i])
        # abc - test case
        # for a it is 1,
        # when you get to b that idx - seen[i] gets you 2
        #  but you add that to rslt so you add 3
        # when you see c -- that itself contributes 3 i.e., a b c
        #  but it also contributes ab bc abc - so total of 6
        # similarly if it repeats
        rslt,curr = 0,0

        for idx,chq in enumerate(s):
            i = ord(chq) - ord("a")

            curr += (idx - seen[i])
            seen[i] = idx 
            rslt += curr
        return rslt


# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna