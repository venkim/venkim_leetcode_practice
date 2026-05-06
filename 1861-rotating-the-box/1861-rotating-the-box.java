class Solution {
    private static final char OBSTA = '*';
    private static final char STONE = '#';
    private static final char EMPTY = '.';
    int m, n;
    public char[][] rotateTheBox(char[][] boxGrid) {
        this.m = boxGrid.length;
        this.n = boxGrid[0].length;

        char[][] rslt = new char[n][m];
        // first move all the obstacles to the right most position
        // possible - i.e., they are going to falling
        for(int i = 0; i < m; i++){
            // maintain the position of empty
            int emptyPos = n-1;
            for(int j = n - 1; j >= 0; j--){
                char elem = boxGrid[i][j];
                if (elem == OBSTA){
                    emptyPos = j - 1; 
                } else if (elem == STONE){
                    boxGrid[i][j] = EMPTY;
                    boxGrid[i][emptyPos] = STONE;
                    emptyPos -= 1;
                }
            }
        }

        // i th row will become m - i - 1 th column
        for(int i = 0; i < m ; i++){
            int tgtCol = m - 1 - i;
            for(int j = 0; j < n; j++){
                rslt[j][tgtCol] = boxGrid[i][j];
            }
        }
        return rslt;
    }
}