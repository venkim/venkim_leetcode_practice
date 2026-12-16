class Solution:
    def findFarmland(self, land: list[list[int]]) -> list[list[int]]:
        self.m = len(land) 
        self.n = len(land[0])
        self.rslt = []
        self.dirs = [[1,0],[0,-1],[-1,0],[0,1]]
        for i in range(self.m):
            for j in range(self.n):
                if land[i][j] == 1:
                    self.bfs(i, j, land)
        return self.rslt
    def bfs(self, u: int, v: int, land: list[list[int]]):
        q = deque()
        q.append([u,v])
        land[u][v] = 2
        lftbotx,lftboty,rgttopx,rgttopy = self.m, self.n, -1,-1
        while q:
            [u,v] = q.popleft()
    
            lftbotx = min(lftbotx, u)
            lftboty = min(lftboty, v)
            rgttopx = max(rgttopx, u)
            rgttopy = max(rgttopy, v)

            for dir in self.dirs:
                nx = u + dir[0]
                ny = v + dir[1]
                if 0 <= nx < self.m and 0 <= ny < self.n:
                    if land[nx][ny] == 1:
                        q.append([nx, ny])
                        land[nx][ny] = 2

        self.rslt.append( [lftbotx, lftboty, rgttopx, rgttopy] )

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna