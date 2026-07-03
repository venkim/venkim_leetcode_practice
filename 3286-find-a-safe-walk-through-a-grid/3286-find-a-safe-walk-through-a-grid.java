class Solution {
    int[][] mat;
    int m, n;
    private static int[][] dirs = {
        {1,0},{0,-1},{-1,0},{0,1}
    };
    public boolean findSafeWalk(List<List<Integer>> grid, int health) {
        this.m = grid.size();
        this.n = grid.get(0).size();
        this.mat = new int[m][n];
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                mat[i][j] = grid.get(i).get(j);
            }
        }

        PriorityQueue<int[]> pq = new PriorityQueue<int[]>(
            new Comparator<int[]>(){
                public int compare(int[] a, int[] b){
                    return b[0] - a[0];
                }
            }
        );
        Set<String> vis = new HashSet<>();
        pq.offer(new int[]{health - mat[0][0], 0, 0});
        vis.add("" + 0 + "$" + 0);
        while (!pq.isEmpty()){
            int[] cur = pq.poll();
            int curhealth = cur[0];
            int x = cur[1];
            int y = cur[2];
            System.out.println("got polled x = " + x + " y = " + y + " ch = " + curhealth);
            if (curhealth < 1)
                continue;
            
            if (x == m-1 && y == n-1) 
                return true;
            
            for(int[] dir: dirs){
                int nx = x + dir[0];
                int ny = y + dir[1]; 
                // not valid
                if (!isValid(nx, ny)) 
                    continue;
                // already visited.
                if (!vis.add(nx + "$" + ny))
                    continue;

                pq.offer(new int[]{curhealth - mat[nx][ny], nx, ny}); 
            }
        }
        return false;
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