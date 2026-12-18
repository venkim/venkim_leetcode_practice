class Solution:
    lftbrk, rgtbrk = '(',')'
    def longestValidParentheses(self, s: str) -> int:
        lftopen, rgtopen = 0, 0
        maxlen = 0
        for chq in s:
            if chq == self.lftbrk:
                lftopen += 1
            elif chq == self.rgtbrk:
                rgtopen += 1
            
            if lftopen == rgtopen:
                maxlen = max(maxlen, 2*lftopen)
            if rgtopen > lftopen:
                lftopen, rgtopen = 0, 0
        
        lftopen, rgtopen = 0, 0
        n = len(s)
        for i in range(n-1, -1, -1):
            chq = s[i]
            if chq == self.rgtbrk:
                rgtopen += 1
            elif chq == self.lftbrk:
                lftopen += 1
            
            if lftopen == rgtopen:
                maxlen = max(maxlen, 2*lftopen)
            elif lftopen > rgtopen:
                lftopen, rgtopen = 0, 0
        
        return maxlen


        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna