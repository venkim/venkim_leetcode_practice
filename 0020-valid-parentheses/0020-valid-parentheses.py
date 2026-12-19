class Solution:
    def isValid(self, s: str) -> bool:
        brktmap = {
            "]": "[",
            "}": "{",
            ")": "("
        }
        stk = []
        for chq in s:
            if stk:
                if chq in brktmap:
                    if brktmap[chq] != stk[-1]:
                        return False
                    else:
                        stk.pop()
                else:
                    stk.append(chq)
            else:
                stk.append(chq)
        if stk:
            return False
        return True
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna