class Solution:
    def trap(self, height: list[int]) -> int:
        n = len(height)
        lft, rgt = 0, n-1
        lfthgt, rgthgt = 0, 0
        totwater, curwater = 0, 0
        while lft <= rgt:
            lfthgt = max(lfthgt, height[lft])
            rgthgt = max(rgthgt, height[rgt])

            if (lfthgt < rgthgt):
                curwater = lfthgt - height[lft]
                totwater += curwater
                lft += 1
            else:
                curwater = rgthgt - height[rgt]
                totwater += curwater
                rgt -= 1
        return totwater

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna