class Solution:
    def dailyTemperatures(self, temps: list[int]) -> list[int]:
        n  = len(temps)
        dq = []
        rslt = [0] * n
        for rgt in range(n):
            curtemp = temps[rgt]
            while dq and temps[ dq[-1] ] < curtemp:
                colderday = dq[-1]
                rslt[ colderday ] = rgt - colderday
                dq.pop()
                 
            dq.append( rgt ) 
        return rslt


# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna