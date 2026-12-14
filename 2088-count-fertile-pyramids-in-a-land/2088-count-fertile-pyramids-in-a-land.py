class Solution:
    def countPyramids(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        f = [ [0] * n for _ in range(m)]
        rslt = 0

        #upright pyramids
        for i in range(m-1, -1, -1):
            for j in range(n):
                if grid[i][j] == 0:
                    f[i][j] = -1
                elif i == m-1 or j == n - 1 or j == 0:
                    f[i][j] = 0
                else:
                    f[i][j] = 1 + min(f[i+1][j-1], min(f[i+1][j], f[i+1][j+1]))
                    rslt += f[i][j]
        
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 0:
                    f[i][j] = -1
                elif i == 0 or j == 0 or j == n - 1:
                    f[i][j] = 0
                else:
                    f[i][j] = 1 + min(f[i-1][j], min(f[i-1][j-1], f[i-1][j+1]))
                    rslt += f[i][j]
        
        return rslt

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna