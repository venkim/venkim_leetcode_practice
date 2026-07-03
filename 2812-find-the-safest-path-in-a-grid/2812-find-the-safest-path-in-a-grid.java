class Solution {
    public int[][] dirs = {
        {1,0},{0,-1},{-1,0},{0,1}
    };
    int m, n;
    public int maximumSafenessFactor(List<List<Integer>> grid) {
        this.m = grid.size();
        this.n = grid.get(0).size();
        if (grid.get(0).get(0) == 1 || grid.get(m-1).get(n-1) == 1){
            return 0;
        }
        Queue<int[]> multisourceq = new LinkedList<>();
        int[][] dist = new int[m][n];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if (grid.get(i).get(j) == 1){
                    // thief cell
                    dist[i][j] = 0;
                    multisourceq.add(new int[]{i, j});
                } else {
                    dist[i][j] = -1;    // stands for to be calculated.
                }
            }
        }

        // now use the existing entries with dist[i][j] == 0 to calculate others
        while (!multisourceq.isEmpty()){
            int[] cur = multisourceq.poll();
            int x = cur[0];
            int y = cur[1];
            for(int[] dir : dirs){
                int nx = x + dir[0];
                int ny = y + dir[1];
                if (!isValid(nx, ny)) continue;

                if (dist[nx][ny] == -1){
                    dist[nx][ny] = dist[x][y] + 1;
                    multisourceq.offer(new int[]{nx, ny});
                }
            }
        }

        // now having calculated all the distances from thieves for each cell
        // let us try to stich a neat path with max distance from thieves.
        // instead of find each path and finding max , let us see what is the max 
        // lo is 0 -i.,e thrugh thieves -- hi -- max - as we scan all
        int lo = 0, hi = 0;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                hi = Math.max(hi, dist[i][j]);
            }
        }
        // use binary search below to see if we can find the value between lo and hi
        // that is safe.
        int rslt = 0;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (isValidSafeness(dist, mid)){
                rslt = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return rslt;
    }
    private boolean isValid(int u, int v){
        if (u < 0 || v < 0 || u >= m || v >= n)
            return false;
        return true;
    }
    // Check if a path exists with given minimum safeness value
    private boolean isValidSafeness(int[][] grid, int minSafeness) {
        int n = grid.length;

        // Check if the source and destination cells satisfy minimum safeness
        if (grid[0][0] < minSafeness || grid[n - 1][n - 1] < minSafeness) {
            return false;
        }

        Queue<int[]> traversalQueue = new LinkedList<>();
        traversalQueue.add(new int[]{0, 0});
        boolean[][] visited = new boolean[n][n];
        visited[0][0] = true;

        // Breadth-first search to find a valid path
        while (!traversalQueue.isEmpty()) {
            int[] curr = traversalQueue.poll();
            if (curr[0] == n - 1 && curr[1] == n - 1) {
                return true; // Valid path found
            }
            // Check neighboring cells
            for (int[] d : dirs) {
                int di = curr[0] + d[0];
                int dj = curr[1] + d[1];
                // Check if the neighboring cell is valid, unvisited and satisfying minimum safeness
                if (isValidCell(grid, di, dj) && 
                    !visited[di][dj] && 
                    grid[di][dj] >= minSafeness) {
                    visited[di][dj] = true;
                    traversalQueue.add(new int[]{di, dj});
                }
            }
        }

        return false; // No valid path found
    }
       // Check if a given cell lies within the grid
    private boolean isValidCell(int[][] mat, int i, int j) {
        int n = mat.length;
        return i >= 0 && j >= 0 && i < n && j < n;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna