class Solution:
    def convert(self, s: str, numRows: int) -> str:
        sary = [[] for _ in range(numRows)]

        idx, slen = 0, len(s)
        while (idx < slen):
            for i in range(numRows):
                if idx < slen:
                    sary[i].append(s[idx])
                else:
                    break
                idx += 1
            for i in range(numRows - 2, 0, -1):
                if idx < slen:
                    sary[i].append(s[idx])
                else:
                    break
                idx += 1
        
        rslt = ""
        for i in range(numRows):
            rslt += "".join(sary[i])
        return rslt

        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna