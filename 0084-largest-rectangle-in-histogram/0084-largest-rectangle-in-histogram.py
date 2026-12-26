class Solution:
    def largestRectangleArea(self, heights: list[int]) -> int:
        n = len(heights)
        stk = []
        curarea, maxarea = 0, 0
        for i in range(n):
            while stk and heights[ stk[-1] ] > heights[i]:
                # consider the one you are popping as the one you center
                mididx = stk.pop()
                midhgt = heights[mididx]

                lftboundary = -1
                if stk:
                    lftboundary = stk[-1]
                rgtboundary = i
                curwid = rgtboundary - lftboundary - 1
                curarea = curwid * midhgt
                maxarea = max(curarea, maxarea)
            stk.append(i)

        while stk:
            mididx = stk.pop()
            midhgt = heights[mididx]

            lftboundary = -1
            if stk:
                lftboundary = stk[-1]
            rgtboundary = n
            curwid = rgtboundary - lftboundary -1
            curarea = curwid * midhgt
            maxarea = max(curarea, maxarea)
        
        return maxarea
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna