class Solution {
    public List<Integer> spiralOrder(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        List<Integer> spiral = new ArrayList<>();
        int lft = 0, rgt = n-1, top = 0, bot = m-1;
        while (spiral.size() < m*n){
            // left to right - top row is same, cols roll through
            for(int col = lft; col <= rgt && spiral.size() < m*n; col++){
                spiral.add( mat[top][col] );
            }

            // next travel top to bottom on row, with column = rgt
            for(int row = top + 1; row < bot  && spiral.size() < m*n; row++){
                spiral.add( mat[row][rgt] );
            }

            // next travel right to left with the row being hte bot
            for(int col = rgt; col >= lft && spiral.size() < m*n; col--){
                spiral.add( mat[bot][col] );
            }

            // next travel on lft col with rows from bot to top
            for(int row = bot -1; row > top && spiral.size() < m*n; row--){
                spiral.add( mat[row][lft] );
            }
            lft += 1;
            rgt -= 1;
            top += 1;
            bot -= 1;
        }
        return spiral;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna