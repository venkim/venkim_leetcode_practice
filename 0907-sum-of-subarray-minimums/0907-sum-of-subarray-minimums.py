class Solution:
    
    def sumSubarrayMins(self, arr: list[int]) -> int:
        self.modx = 10**9 + 7
        n = len(arr)
        #lft bound stands for index up to which this element is min
        lftbnd = [-1]*n
        #rgt bound stands for index up to which this element is min
        rgtbnd = [n]*n
        
        rgt = 0
        mindq = []
        while rgt < n:
            while mindq and arr[ mindq[-1] ] >= arr[rgt]:
                mindq.pop()
            if mindq:
                lftbnd[rgt] = mindq[-1] 
            mindq.append(rgt)
            rgt += 1

        mindq.clear() 
        lft = n - 1
        while lft >= 0:
            while mindq and arr[ mindq[-1] ] > arr[lft]:
                mindq.pop()
            if mindq:
                rgtbnd[lft] = mindq[-1]
            mindq.append( lft )
            lft -= 1

        rslt = 0
        for i in range(n):
            contrib = (i - lftbnd[i]) * (rgtbnd[i] - i) * arr[i]
            rslt = (rslt + contrib) % self.modx
        return rslt

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna