class Solution:
    def appealSum(self, s: str) -> int:
        n = len(s)
        #position of each character 
        last = [-1]*26

        rslt = 0
        for idx,chq in enumerate(s):
            ichq = ord(chq) - ord("a")
            lftlen = (idx - last[ichq])
            rgtlen = (n - idx)
            rslt += lftlen * rgtlen

            last[ichq] = idx
        return rslt


# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna