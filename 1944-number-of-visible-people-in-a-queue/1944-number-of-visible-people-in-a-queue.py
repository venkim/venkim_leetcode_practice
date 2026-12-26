class Solution:
    def canSeePersonsCount(self, heights: list[int]) -> list[int]:
        n = len(heights)
        rslt = [0]*n

        stk = []
        for idx,val in enumerate(heights):
            while stk and heights[ stk[-1] ] < val:
                shortie = stk.pop()
                rslt[shortie] += 1
            if stk:
                rslt[stk[-1]] += 1

            stk.append(idx)
        return rslt

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna