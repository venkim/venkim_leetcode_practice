class Solution {
    private static final char STONE = '#';
    private static final char OBSTA = '*';
    private static final char EMPTY = '.';
    int m, n;
    public char[][] rotateTheBox(char[][] boxGrid) {
        this.m = boxGrid.length;
        this.n = boxGrid[0].length;

        char[][] rslt = new char[n][m];

        for(int i = 0; i < m; i++){
            int empty = n - 1;
            for(int j = n-1; j >= 0; j--){
                char elem = boxGrid[i][j];
                if (elem == OBSTA){
                    empty = j - 1;
                } else if (elem == STONE){
                    boxGrid[i][j] = EMPTY;
                    boxGrid[i][empty] = STONE;
                    empty -= 1;
                }
            }
        }

        for(int i = 0; i < m; i++){
            int tgtcol = m - 1 - i;
            for(int j = 0; j < n; j++){
                rslt[j][tgtcol] = boxGrid[i][j];
            }
        }
        return rslt;
    }
}