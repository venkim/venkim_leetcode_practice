class Solution {
    int[][] grid;
    int m, n;
    int gid = 11;
    private static final int ONEX = 1;
    private static final int ZERO = 0;
    private static final int[][] dirs = {
        {-1,0}, {0,1}, {1,0}, {0,-1}
    };
    public int largestIsland(int[][] grid) {
        this.grid = grid;
        this.m = grid.length;
        this.n = grid[0].length;
        Map<Integer,Integer> areamap = new HashMap<>();
        int maxArea = 0;

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if (grid[i][j] == ONEX){
                    // System.out.println("identity calling with i = " + i + " j = " + j);
                    int sz = identify(i, j);
                    System.out.println("sz is = " + sz);
                    areamap.put(gid, sz);
                    maxArea = Math.max(maxArea, sz);
                    gid++;
                    //System.out.println("sz is " + sz);
                }
            }
        }

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if (grid[i][j] == ZERO){
                    Set<Integer> neighSet = new HashSet<>();
                    for(int[] dir: dirs){
                        int nx = i + dir[0];
                        int ny = j + dir[1];
                        if (!isValid(nx, ny)) continue;
                        int curid = grid[nx][ny];
                        if (curid != 0)
                            neighSet.add( curid );
                    }

                    int curArea = 0;
                    for(int id: neighSet){
                        curArea += areamap.get(id);
                    }
                    // include the current ZERO location - as it is switched.
                    maxArea = Math.max(maxArea, 1 + curArea);
                }
            }
        }
        return maxArea;
    }
    private int identify(int u, int v){
        int sz = 0;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{u, v});
        while (!q.isEmpty()){
            int[] curr = q.poll();
            int x = curr[0];
            int y = curr[1];
            grid[x][y] = gid;
            //System.out.println("x = " + x + " y - " + y + " gid = " + gid);
            sz += 1;
            for(int [] dir: dirs){
                int nx = x + dir[0];
                int ny = y + dir[1];
                if (!isValid(nx, ny)) continue;
                if (grid[nx][ny] != ONEX){
                    continue;
                }
                grid[nx][ny] = gid;
                q.offer(new int[]{nx, ny});
            }
        }
        return sz;
    }
    private boolean isValid(int u, int v){
        if (u < 0 || u >= m) return false;
        if (v < 0 || v >= n) return false;
        return true;
    }
}