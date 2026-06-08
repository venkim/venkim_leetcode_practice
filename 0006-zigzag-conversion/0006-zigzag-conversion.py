class Solution:
    def convert(self, s: str, numRows: int) -> str:
        if (numRows == 1):
            return s

        sary = [[] for _ in range(numRows) ]
        idx = 0
        dirdown = False
        for chq in s:
            sary[idx].append(chq) 
            if idx == 0 or idx == numRows - 1:
                dirdown = not dirdown
            incr = 1
            if (dirdown):
                incr = 1
            else:
                incr = -1
            idx += incr
        
        rslt = ""
        for lst in sary:
            t = "".join(lst)
            rslt += t
        return rslt
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna