class Solution:
    # n X n matrix -- each of rows and columns is sorted in asc order
    def kthSmallest(self, matrix: list[list[int]], k: int) -> int:
        self.n = len(matrix)
        if self.n == 1 and k == 1:
            return matrix[0][0]
        
        lo, hi = matrix[0][0], matrix[self.n - 1][self.n - 1]
        rslt = lo
        while lo <= hi:
            midval = lo + (hi - lo)//2
            cntsmaller = self.getSmallerCount(matrix, midval)
            if cntsmaller >= k:
                rslt = midval
                hi = midval - 1
            elif cntsmaller < k:
                lo = midval + 1
           
        return rslt
    def getSmallerCount(self, matrix: list[list[int]], target: int) -> int:
        row, col, cnt = 0, self.n - 1, 0
        while row < self.n and col >= 0:
            if matrix[row][col] > target:
                col -= 1
            else:
                cnt += (col + 1)
                row += 1
        return cnt

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna