class Solution:
    def longestArithmetic(self, a: List[int]) -> int:
        n = len(a)
        lftendlen = [1]*n
        rgtstalen = [1]*n

        lftendlen[1] = 2

        for i in range(2, n):
            diff1 = a[i] - a[i-1]
            diff2 = a[i-1] - a[i-2]
            if diff1 == diff2:
                lftendlen[i] = lftendlen[i-1] + 1
            else:
                lftendlen[i] = 2
        
        rgtstalen[n-2] = 2
        for i in  range(n-3, -1, -1):
            diff1 = a[i] - a[i+1]
            diff2 = a[i+1] - a[i+2]
            if diff1 == diff2:
                rgtstalen[i] = rgtstalen[i+1] + 1
            else:
                rgtstalen[i] = 2
        
        maxlen = 1
        for i in range(n):
            maxlen = max(maxlen, lftendlen[i])
            maxlen = max(maxlen, rgtstalen[i])
            # replacing this element - perhaps 
            if i > 0:
                maxlen = max(maxlen, 1 + lftendlen[i-1])
                
            if i + 1 < n:
                maxlen = max(maxlen, 1 + rgtstalen[i+1])
        
            if i > 0 and i < n-1:
                gap = a[i+1] - a[i-1]
                if gap % 2 == 0:
                    middiff = gap / 2
                    lftlen, rgtlen = 1,1
                    if i >=2 and middiff == a[i-1] - a[i-2]:
                        lftlen = lftendlen[i-1]
                    if i+2 < n and middiff == a[i+2] - a[i+1]:
                        rgtlen = rgtstalen[i+1]
                    maxlen = max(maxlen, lftlen + 1 + rgtlen)
        return maxlen

            
            

            

        return maxlen



           

        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna