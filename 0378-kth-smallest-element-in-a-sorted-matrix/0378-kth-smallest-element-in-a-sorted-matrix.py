class Solution:
    def kthSmallest(self, matrix: list[list[int]], k: int) -> int:
        self.matrix = matrix
        self.n = len(self.matrix)

        loval, hival = matrix[0][0], matrix[self.n-1][self.n-1]
        rslt = loval
        while loval <= hival:
            midval = loval + (hival - loval) // 2
            cntsmaller = self.getCountSmaller( midval ) 
            if cntsmaller >= k:
                rslt = midval
                hival = midval - 1
            else:
                loval = midval + 1
        return rslt
    def getCountSmaller(self, target: int) -> int:
        row, col = 0, self.n - 1
        rslt = 0
        while row < self.n and col >= 0:
            if col >= 0 and self.matrix[row][col] > target:
                col -= 1
            else:
                rslt += (1 + col)
                row += 1
        return rslt
        

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna