class Solution {
    private static final char HASH = '#';
    String word;
    char[][] board;
    int m, n;
    private int[][] dirs = {
        {1,0},{0,-1},{-1,0},{0,1}
    };
    public boolean exist(char[][] board, String word) {
        this.board = board;
        this.word = word;
        this.m = board.length;
        this.n = board[0].length;

        if (m == 1 && n == 1 && word.length() == 1){
            if (word.charAt(0) == board[0][0]){
                return true;
            }
            return false;
        }

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if (dfs(i, j, 0, word)){
                    return true;
                }
            }
        }
        return false;
    }
    private boolean dfs(int i, int j, int idx, String word){
        if (idx == word.length()) return true;

        if (!isValid(i, j )) return false;

        if (word.charAt(idx) != board[i][j]){
            return false;
        }
        char save = board[i][j];
        board[i][j] = HASH;
        for(int[] dir: dirs){
            int nx = i + dir[0];
            int ny = j + dir[1];
            if (!isValid(nx, ny)){
                continue;
            }
            if (dfs(nx, ny, idx + 1, word))
                return true;
        }
        board[i][j] = save;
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