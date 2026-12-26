class Solution:
    def largestRectangleArea(self, heights: list[int]) -> int:
        n = len(heights)
        stk = []
        curarea, maxarea = 0, 0
        for i in range(n):
            while stk and heights[stk[-1]] > heights[i]:
                xcurhgt = heights[ stk.pop() ]
                lftboundary = -1
                if stk:
                    lftboundary = stk[-1]
                rgtboundary = i
                curwid = rgtboundary - lftboundary -1
                curarea = curwid * xcurhgt
                maxarea = max(maxarea, curarea) 
            stk.append(i)

        while stk:
            xcurhgt = heights[ stk.pop() ]
            rgtboundary = n
            lftboundary = -1
            if stk:
                lftboundary = stk[-1]
            curwid = rgtboundary - lftboundary - 1
            curarea = curwid * xcurhgt
            maxarea = max(maxarea, curarea) 


        return maxarea 
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna