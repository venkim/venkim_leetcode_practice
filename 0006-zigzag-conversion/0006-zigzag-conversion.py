class Solution:
    def convert(self, s: str, numRows: int) -> str:
        if (numRows == 1):
            return s
        sary = [[] for _ in range(numRows)]

        currow = 0
        dirdown = False
        for chq in s:
            sary[currow].append(chq)
            if currow == 0 or currow == numRows - 1:
                 dirdown = False if dirdown else True
            currow += (1 if dirdown else -1) 
        
        rslt = ""
        for lst in sary:
            t = "".join(lst)
            rslt += t
        return rslt


# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna