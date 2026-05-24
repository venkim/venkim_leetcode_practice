class Solution {
    int m, n;
    char[][] board;
    String word;
    private static final int[][] dirs = {
        {1,0},{0,-1},{-1,0},{0,1}
    };
    private static final char HASH = '#';
    public boolean exist(char[][] board, String word) {
        this.board = board;
        this.word = word;
        this.m = board.length;
        this.n = board[0].length;
        if (m == 1 && n == 1){
            if (word.length() == 1){
                return word.charAt(0) == board[0][0];
            }
        }
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                boolean tres = helper(i, j, 0);
                if (tres) return true;
            }
        }
        return false;
    }
    private boolean helper(int u, int v, int idx){
        if (word.length() == idx){
            return true;
        }
        char chq = board[u][v];
        if (chq != word.charAt(idx)){
            return false;
        }
        char save = board[u][v];
        board[u][v] = HASH;
        for(int[] dir : dirs){
            int nx = u + dir[0];
            int ny = v + dir[1];
            if (!isValid(nx, ny))
                continue;
            boolean partial = helper(nx, ny, idx + 1);
            if (partial) return true;
        }
        board[u][v] = save;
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
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna