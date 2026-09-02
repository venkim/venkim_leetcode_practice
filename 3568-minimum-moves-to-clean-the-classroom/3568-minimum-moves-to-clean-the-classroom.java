class Solution {
    int m, n;
    int[][] littergrid;
    int stax, stay;
    int littercount;
    private static final char STARTX = 'S';
    private static final char LITTER = 'L';
     private static final char RESTART = 'R';
    private static final char OBSTACLE = 'X';
    private static int[][] dirs = {
        {-1,0},{0,1},{1,0},{0,-1}
    };
    public int minMoves(String[] classroom, int energy) {
        this.littercount = 0;
        this.m = classroom.length;
        this.n = classroom[0].length();
        this.stax = -1;
        this.stay = -1;
        this.littergrid = new int[m][n];

        for(int i = 0;i < m; i++){
            for(int j = 0;j < n; j++){
                char chq = classroom[i].charAt(j);
                if (chq == STARTX){
                    stax = i;
                    stay = j;
                } else if (chq == LITTER){
                    littergrid[i][j] = littercount++;
                }
            }
        }

        if (littercount == 0) return 0;
        int targetMask = (1 << littercount) - 1;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{stax, stay, energy, 0, 0});

        boolean[][][][] visited = new boolean[m][n][energy+1][1<<littercount];
        visited[stax][stay][energy][0] = true;

        while (!q.isEmpty()){
            int[] curr = q.poll();
            int r = curr[0], c = curr[1], e = curr[2], mask = curr[3], steps = curr[4];

            for(int i = 0; i < 4; i++){
                int nx = r + dirs[i][0];
                int ny = c + dirs[i][1];

                if (nx >= 0 && nx < m && ny >= 0 && ny < n &&
                    classroom[nx].charAt(ny) != OBSTACLE){
                    int nxt_e = e - 1;
                    int nxt_mask = mask;
                    char nxt_cell = classroom[nx].charAt(ny);

                    if (nxt_cell == LITTER){
                        nxt_mask |= (1 << littergrid[nx][ny]);
                    }
                    if (nxt_mask == targetMask){
                        return steps + 1;
                    }
                    if (nxt_cell == targetMask){
                        return steps + 1;
                    }
                    if (nxt_cell == RESTART){
                        nxt_e = energy;
                    }
                    if (nxt_e == 0 && nxt_cell != RESTART)
                        continue;
                    if (!visited[nx][ny][nxt_e][nxt_mask]){
                        visited[nx][ny][nxt_e][nxt_mask] = true;
                        q.offer( new int[]{nx, ny, nxt_e, nxt_mask, steps + 1});
                    }
                }
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna