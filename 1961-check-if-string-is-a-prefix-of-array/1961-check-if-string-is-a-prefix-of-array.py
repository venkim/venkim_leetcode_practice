class Solution:
    def isPrefixString(self, s: str, words: list[str]) -> bool:
        n = len(s)
        i = 0
        for word in words:
            for chq in word:
                if i < n and chq == s[i]:
                    i += 1
                else:
                    return False
            # after fully matching a word
            if i == n:
                return True
        if i == n:
            return True
        return False
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna