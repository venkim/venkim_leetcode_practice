class Solution:
    def __init__(self):
        self.dirs = [[1,0],[0,-1],[-1,0],[0,1]]
        self.m = 0
        self.n = 0
    def colorGrid(self, n: int, m: int, sources: list[list[int]]) -> list[list[int]]:
        # n -- number of rows of grid
        # m -- number of cols of grid
        # 2D int array sources [ri, ci, colori]
        self.n = n
        self.m = m
        # sort the sources by color in descending order
        sources.sort(key=lambda x: -x[2])

        rslt = [[0]*m for i in range(n)]
        for i,j,v in sources:
            rslt[i][j] = v
        
        for i,j,v in sources:
            #print("i = " + str(i) + " j = " + str(j) + " v = " + str(v))
            for dir in self.dirs:
                x = i + dir[0]
                y = j + dir[1]
                #print("x = " + str(x) + " y = " + str(y))
                if not self.isValid(x, y):
                    continue
                if rslt[x][y] == 0:
                    rslt[x][y] = v
                    sources.append([x,y,v])
        return rslt
    def isValid(self, x: int, y: int) -> boolean:
        if x < 0 or x >= self.n or y < 0 or y >= self.m:
            return False
        return True


        