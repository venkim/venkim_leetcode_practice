class Solution:
    def calculateScore(self, word: str, chars: str, limits: list[int]) -> int:
        scoremap = defaultdict(int)
        for idx, chq in enumerate(chars):
            scoremap[chars[idx]] = limits[idx]
        
        print("scoremap is ", scoremap)

        rslt = 0
        for chq in word:
            if chq in scoremap:
                if scoremap[chq] > 0:
                    rslt += 1
                    scoremap[chq] -= 1
        return rslt


# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna