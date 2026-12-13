class Solution:
    def replaceDigits(self, s: str) -> str:
        rslt = list(s)
        for idx in range(1, len(s), 2):
            rslt[idx] = self.shiftcx(s[idx-1], s[idx])
        return "".join(rslt)


    def shiftcx(self, chq: char, sx: int):
        return chr(ord(chq) + int(sx))
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna