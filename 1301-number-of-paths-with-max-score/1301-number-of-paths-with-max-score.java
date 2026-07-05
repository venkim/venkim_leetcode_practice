class Solution {
    private static int[][] dirs = {
        {-1,0},{0,-1},{-1,-1}
    };
    private static final int MOD = (int)(1e9+7);
    int m, n;
    List<String> board;
    private static final char SCHAR = 'S';
    private static final char ECHAR = 'E';
    private static final char XCHAR = 'X';
    public int[] pathsWithMaxScore(List<String> board) {
        this.m = board.size();
        this.n = board.get(0).length();
        this.board = board;

        // keeps the score you can get starting from this point.
        long[][] dp = new long[m][n];
        long[][] cnt = new long[m][n];

        for(int i = 0; i < m; i++){
            Arrays.fill(dp[i], -1);
        }
        dp[0][0] = 0l;   // 
        cnt[0][0] = 1l;

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if (i == 0 && j == 0) continue;
                char chq = board.get(i).charAt(j);
                if (chq == XCHAR) continue;
                long best = -1, numways = 0;
                for(int[] dir : dirs){
                    int nx = i + dir[0];
                    int ny = j + dir[1];
                    if (nx < 0 || ny < 0 || dp[nx][ny] == -1)
                        continue;
                    if (dp[nx][ny] > best){
                        best = dp[nx][ny];
                        numways = cnt[nx][ny];
                    }  else if (dp[nx][ny] == best){
                        numways = (numways + cnt[nx][ny]) % MOD; 
                    }
                }
                if (best == -1)
                    continue;       // unreachable
                int val = (chq == 'E' || chq == 'S') ? 0 : (chq - '0');
                dp[i][j] = best + val;
                cnt[i][j] = numways;
            }
        }
        if (dp[m-1][n-1] == -1) return new int[]{0,0};
        return new int[]{ (int)(dp[m-1][n-1]), (int)(cnt[m-1][n-1]) };
        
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