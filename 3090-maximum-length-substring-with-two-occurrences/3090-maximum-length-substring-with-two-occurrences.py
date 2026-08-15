class Solution:
    def maximumLengthSubstring(self, s: str) -> int:
        count = [0] * 26
        lft = 0
        rslt = 0
        for rgt, chq in enumerate(s):
            c = ord(chq) - ord("a")
            count[c] += 1
            while count[c] > 2:
                ch2 = ord( s[lft] ) - ord("a")
                count[ch2] -= 1
                lft += 1
            rslt = max(rslt, rgt - lft + 1)
        return rslt

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna