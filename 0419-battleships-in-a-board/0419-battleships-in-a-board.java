class Solution {
    private static final char XCHAR = 'X';
    private static final char YCHAR = 'Y';
    private static final int[][] dirs = {
        {1,0},{0,-1},{-1,0},{0,1}
    };
    int m, n;
    public int countBattleships(char[][] board) {
        this.m = board.length; 
        this.n = board[0].length;

        int cnt = 0;
        for(int i = 0; i < m; i += 1){
            for(int j = 0; j < n; j += 1){
                if (board[i][j] == XCHAR){
                    bfs(board, i, j);
                    cnt += 1;
                }
            }
        }
        return cnt;
    }
    private void bfs(char[][] board, int u, int v){
        Queue<int[]> q = new LinkedList<>();
        // System.out.println("u =  " + u + " v = " + v);
        q.offer(new int[]{u,v});

        while (!q.isEmpty()){
            int[] curr = q.poll();
            int x = curr[0];
            int y = curr[1];
            board[x][y] = YCHAR;

            for(int[] dir: dirs){
                int nx = x + dir[0];
                int ny = y + dir[1];
                //System.out.println("nx = " + nx + " ny = " + ny);
                if (!isValid(nx, ny)) continue;
                if (board[nx][ny] == XCHAR)
                    q.offer(new int[]{nx,ny});
            }
        }
    }
    private boolean isValid(int u, int v){
        if (u < 0 || u >= m) return false;
        if (v < 0 || v >= n) return false;
        return true;
    }
}