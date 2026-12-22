class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        frqmap = Counter(s)
        sortedfrq = sorted(frqmap.items(), key=lambda x : x[1])

        unqcnt = len(frqmap)
        numdel = 0
        if unqcnt <= k:
            return 0

        for key,val in sortedfrq:
            numdel += val
            unqcnt -= 1

            if unqcnt == k:
                return numdel

        return numdel

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna