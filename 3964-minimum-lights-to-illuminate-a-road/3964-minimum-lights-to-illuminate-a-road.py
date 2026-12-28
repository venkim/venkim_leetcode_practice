class Solution:
    # difference techinque coupled with cumulative sum
    def minLights(self, lights: list[int]) -> int:
        n = len(lights)
        # difference array technique - used to mark the start and end points
        # then a cumsum is taken to get the total brighness
        diffary = [0] *n
        for i in range(n):
            if lights[i] > 0:
                lft = max(0,   i - lights[i] )
                rgt = min(n-1, i + lights[i] )

                diffary[lft] += 1
                if rgt + 1 < n:
                    diffary[rgt + 1] -= 1
        
        for i in range(1, n):
            diffary[i] = diffary[i] + diffary[i-1]

        rslt = 0
        for i in range(n):
            if lights[i] == 0 and diffary[i] == 0:
                rslt += 1
                diffary[i] = 1
                if i + 1 < n:
                    diffary[i+1] = 1
                if i + 2 < n:
                    diffary[i+2] = 1
        return rslt

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna