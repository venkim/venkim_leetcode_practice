class Solution:
    def solveNQueens(self, n: int) -> list[list[str]]:
        self.board = [[0]*n for _ in range(n)]
        self.n = n
        self.rslt = []
        self.helper(0)
        return self.rslt
    def helper(self, row:int):
        if row == self.n:
            #print( self.translate(self.board))
            self.rslt.append( self.translate(self.board) )
            return
        for col in range(self.n):
            if self.canplace(row, col):
                self.board[row][col] = 1
                self.helper(row + 1)
                self.board[row][col] = 0

    def canplace(self, row:int, col:int):
        if row == 0:
            return True
        # check the diagonal left wing
        rowx, colx = row, col
        while rowx >= 0 and colx >= 0:
            if self.board[rowx][colx] == 1:
                return False
            rowx -= 1
            colx -= 1
        
        # check the vertical up path
        rowx = row
        while rowx >= 0:
            if self.board[rowx][col] == 1:
                return False
            rowx -= 1
        
        # check the anti diagonal right wing
        rowx, colx = row, col
        while rowx >= 0 and colx < self.n:
            if self.board[rowx][colx] == 1:
                return False
            rowx -= 1
            colx += 1
        return True
    def translate(self, board: list[list[int]]) -> list[str]:
        sampleboard = []
        for i in range(self.n):
            str = ""
            for j in range(self.n):
                if board[i][j] == 1:
                    str += 'Q'
                else:
                    str += '.'
            sampleboard.append(str)
        #print('X sampleboard is ', sampleboard)
        return sampleboard 

        


# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna