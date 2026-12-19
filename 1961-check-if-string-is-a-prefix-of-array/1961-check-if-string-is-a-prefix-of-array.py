class Solution:
    def isPrefixString(self, s: str, words: list[str]) -> bool:
        n = len(words)
        t = ""
        for i in range(n):
            t += words[i]
            if t == s:
                return True
        return False
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna