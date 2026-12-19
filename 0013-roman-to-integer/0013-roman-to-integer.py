valuemap = {
    "I" : 1,
    "V" : 5,
    "X" : 10,
    "L" : 50,
    "C" : 100,
    "D" : 500,
    "M" : 1000
}
class Solution:
    def romanToInt(self, s: str) -> int:
        n = len(s)
        idx, val = 0, 0
        while idx < n:
            if idx + 1 < n:
                if valuemap[s[idx]] < valuemap[s[idx+1]]:
                    val += (valuemap[s[idx+1]] - valuemap[s[idx]])
                    idx += 2
                else:
                    val += valuemap[s[idx]]
                    idx += 1
            else:
                val += valuemap[s[idx]]
                idx += 1
        return val


# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna