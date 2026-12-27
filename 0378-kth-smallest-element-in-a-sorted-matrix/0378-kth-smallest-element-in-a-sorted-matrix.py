class Solution:
    def kthSmallest(self, matrix: list[list[int]], k: int) -> int:
        self.n = len(matrix)
        rslt = 0
        loval, hival = matrix[0][0], matrix[self.n-1][self.n-1]
        
        while loval <= hival:
            midval = loval + (hival - loval) // 2
            cntsmaller = self.getCountSmaller(matrix, midval)
            if cntsmaller >= k:
                rslt = midval
                hival = midval - 1
            else:
                loval = midval + 1
        return rslt
    
    def getCountSmaller(self, matrix: list[list[int]], target: int):
        cntsmaller = 0
        row, col = 0, self.n-1
        while row < self.n and col >= 0:
            if matrix[row][col] > target:
                col -= 1
            else:
                cntsmaller += (col + 1)
                row += 1
        return cntsmaller


# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna