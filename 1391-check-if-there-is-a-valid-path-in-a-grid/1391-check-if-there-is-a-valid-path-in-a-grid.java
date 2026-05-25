class Solution {
    class DSU {
        int n;
        int[] id;
        int[] sz;
        public DSU(int n){
            this.n = n;
            this.id = new int[n];
            this.sz = new int[n];
            for(int i = 0; i < n; i++){
                this.id[i] = i;
                this.sz[i] = 1;
            }
        }
        public int find(int u){
            while (u != id[u]){
                u = id[u];
            }
            return u;
        }
        public boolean connect(int u, int v){
            int paru = find(u);
            int parv = find(v);
            if (paru == parv) return false;
            if (sz[paru] > sz[parv]){
                id[parv] = paru;
                sz[paru] += sz[parv];
            } else {
                id[paru] = parv;
                sz[parv] += sz[paru];
            }
            return true;
        }
    }
    private int getId(int u, int v){
        return u * n + v;
    }
    int m, n;
    int[][] grid;
    DSU dsuins;
    public boolean hasValidPath(int[][] grid) {
        this.grid = grid;
        this.m = grid.length;
        this.n = grid[0].length;

        this.dsuins = new DSU(m*n);

        for(int row = 0; row < m; row += 1){
            for(int col = 0; col < n; col += 1){
                handle(row, col);
            }
        }
        return dsuins.find(getId(0,0)) == dsuins.find(getId(m-1,n-1));
    }
    private void handle(int row ,int col){
        switch (grid[row][col]){
            case 1: 
                detectL(row, col);
                detectR(row, col);
                break;
            case 2: 
                detectU(row, col);
                detectD(row, col);
                break;
            case 3 :
                detectL(row, col);
                detectD(row, col);
                break;
            case 4: 
                detectR(row, col);
                detectD(row, col);
                break;
            case 5 : 
                detectU(row, col);
                detectL(row, col);
                break;
            case 6:
                detectU(row, col);
                detectR(row, col);
        
        }
    }
    private void detectL(int u, int v){
        int neighu = u;
        int neighv = v - 1;
        if (!isValid(neighu, neighv))
            return;
        if (grid[neighu][neighv] == 1 || 
            grid[neighu][neighv] == 4 || 
            grid[neighu][neighv] == 6){
                dsuins.connect( getId(u, v), getId(neighu, neighv));
        }
    }
    private void detectR(int u, int v){
        int neighu = u;
        int neighv = v + 1;
        if (!isValid(neighu, neighv))
            return;
        if (grid[neighu][neighv] == 1 || 
            grid[neighu][neighv] == 3 || 
            grid[neighu][neighv] == 5){
                dsuins.connect( getId(u,v), getId(neighu, neighv));
        }
    }
    private void detectU(int u, int v){
        int nx = u - 1;
        int ny = v;
        if (!isValid(nx, ny))
            return;
        int val = grid[nx][ny];
        if (val == 2 || val == 3 || val == 4){
            dsuins.connect( getId(u,v), getId(nx,ny));
        }
    }
    private void detectD(int u, int v){
        int nx = u + 1;
        int ny = v;
        if (!isValid(nx, ny))
            return;
        int val = grid[nx][ny];
        if (val == 2 || val == 5 || val == 6){
            dsuins.connect(getId(u, v) , getId(nx, ny));
        }

    }
    private boolean isValid(int u, int v){
        if (u < 0 || u >= m || v < 0 || v >= n)
            return false;
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna