class Solution:
    def minLights(self, lights: list[int]) -> int:
        n = len(lights)
        diff = [0] * n
    
        for i in range(n):
            if lights[i] > 0:
                lft = max(0, i - lights[i])
                rgt = min(n-1, i + lights[i])

                diff[lft] += 1
                if rgt + 1 < n:
                    diff[rgt + 1] -= 1
        
        for i in range(1, n):
            diff[i] = diff[i] + diff[i-1]
        
        rslt = 0
        for i in range(n):
            if lights[i] == 0 and diff[i] == 0:
                rslt += 1
                diff[i] = 1
                if i + 1 < n:
                    diff[i+1] = 1
                if i + 2 < n:
                    diff[i+2] = 1
        return rslt

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna