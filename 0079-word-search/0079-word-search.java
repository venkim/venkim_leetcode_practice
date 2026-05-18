class Solution {
    private static final char HASH = '#';
    private static int[][] dirs = {
        {1,0},{0,-1},{-1,0},{0,1}
    };
    char[][] board;;
    int m, n;
    public boolean exist(char[][] board, String word) {
        this.board = board;
        this.m = board.length; 
        this.n = board[0].length;
        if (m == 1 && n == 1 && word.length() == 1){
            if (word.charAt(0) == board[0][0]) 
                return true;
            return false;
        }
        for(int i = 0; i < m; i += 1){
            for(int j = 0; j < n; j += 1){
                if (dfs(i, j, 0, word))
                    return true;
            }
        }
        return false;
    }
    private boolean dfs(int u, int v, int idx, String word){
        if (idx == word.length()){
            return true;
        }
        if (!isValid(u, v)) 
            return false;
        if (word.charAt(idx) == board[u][v]){
            char orig = board[u][v];
            board[u][v] = HASH;
            for(int[] dir : dirs){
                int nx = u + dir[0];
                int ny = v + dir[1];
                if (!isValid(nx, ny)) 
                    continue;
                if (dfs(nx, ny, idx + 1, word))
                    return true;
            }
            board[u][v] = orig;
        } else {
            return false;
        }

        return false;
    }
    private boolean isValid(int u, int v){
        if (u < 0 || u >= m)
            return false;
        if (v < 0 || v >= n)  
            return false;
 
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna