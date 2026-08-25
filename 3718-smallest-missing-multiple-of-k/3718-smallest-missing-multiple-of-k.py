class Solution:
    def missingMultiple(self, nums: List[int], k: int) -> int:
        present = set()
        for x in nums:
            present.add(x)
        cand = k
        while True:
            if cand not in present:
                return cand
            cand += k
        return cand
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna