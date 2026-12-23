class Solution:
    def appealSum(self, s: str) -> int:
        seen = [-1]*26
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