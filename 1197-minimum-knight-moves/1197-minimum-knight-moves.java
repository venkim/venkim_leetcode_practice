class Solution {
    // infinite board -- so need to make a positive even when left and up bounds go neg
    private static int[][] dirs = {
        {-1,-2}, {-1,2}, {-2,-1}, {-2,1},
        {1,2}, {1,-2} ,{2,1},{2,-1}
    };
    int x, y;
    public int minKnightMoves(int x, int y) {
        this.x = x;
        this.y = y;
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{0,0,0});
        boolean[][] seen = new boolean[610][610];
        seen[0][0] = true;
        int steps = 0;
        while (!q.isEmpty()){
            int sz = q.size();
            while (sz-- > 0){
                int[] cur = q.poll();
                int curx = cur[0];
                int cury = cur[1];
                int cursteps = cur[2];
                if (x == curx && y == cury){return cursteps;}
                for(int[] dir: dirs){
                    int nx = curx + dir[0];
                    int ny = cury + dir[1];
                    String key = nx + "$" + ny;
                    if (!seen[ getIdx(nx) ] [ getIdx(ny) ] ){
                        seen[getIdx(nx)][getIdx(ny)] = true;
                        q.offer(new int[]{nx, ny, steps+1});
                    }
                }
            }
            steps++;
        }
        return -1;
    }
    private int getIdx(int u){
        return u + 302;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna