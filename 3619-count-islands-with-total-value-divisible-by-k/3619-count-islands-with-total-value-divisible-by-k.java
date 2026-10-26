class Solution {
    int m, n, k;
    int[][] grid;
    private int[][] dirs = {
        {1,0},{0,-1},{-1,0},{0,1}
    };
    public int countIslands(int[][] grid, int k) {
        this.m = grid.length;
        this.n = grid[0].length;
        this.k = k;
        this.grid = grid;
        int rslt = 0;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                //System.out.println(" i is = " + i + " j is = " + j);
                if (grid[i][j] > 0){
                    long sum = getSum(i , j);
                    //System.out.println("got one sum " + sum);
                    if (sum % k == 0){
                        rslt += 1;
                    }
                    //System.out.println("sum is " + sum + " rslt is " + rslt);
                }
            }
        }
        return rslt;
    }
    private long getSum(int u, int v){
        long sum = 0;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{u, v});
        sum += grid[u][v];
        grid[u][v] = 0;

        while (!q.isEmpty()){
            int[] curr = q.poll();
            int x = curr[0];
            int y = curr[1];
            sum = (sum + grid[x][y]) % k;
            
            for(int[] dir: dirs){
                int nx = x + dir[0];
                int ny = y + dir[1];
                if (!isValid(nx, ny)) continue;                
                if (grid[nx][ny] > 0){
                    sum += grid[nx][ny];
                    grid[nx][ny] = 0;
                    q.offer( new int[]{nx, ny});
                }
            }
        }
        return sum;
    }
    private boolean isValid(int u, int v){
        if (u < 0 || u >= m || v < 0 || v >= n)
            return false;
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna