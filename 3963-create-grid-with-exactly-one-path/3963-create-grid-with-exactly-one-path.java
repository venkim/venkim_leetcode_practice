class Solution {
    // grid - m rows and n columns in grid
    // construct a grid only of DOT and HASH where
    // DOT represents free cell and HASH is an obstacle cell
    // valid path - sequence of free cells -- 
    //     starts at the top-left cell (0, 0)
    //     end at (m-1, n-1)
    //     move right or down only
    //  Any grid s. t. there is exactly one valid path
    private static final char DOTX = '.';
    private static final char HASH = '#'; 
    public String[] createGrid(int m, int n) {
        char[][] grid = new char[m][n];
        for(int col = 0; col < n; col++){
            grid[0][col] = DOTX;
        }
        for(int row = 1; row < m; row++){
            grid[row][n-1] = DOTX;
        }

        for(int col = 0; col < n - 1; col++){
            for(int row = 1; row < m; row++){
                grid[row][col] = HASH;
            }
        }

        String[] rslt = new String[m];
        for(int row = 0; row < m; row++){
            StringBuilder sb = new StringBuilder();
            for(int col = 0; col < n; col += 1){
                sb.append(grid[row][col]);
            }
            rslt[row] = sb.toString();
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna