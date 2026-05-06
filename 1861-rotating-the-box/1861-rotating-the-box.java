class Solution {
    private static final char STONE = '#';
    private static final char OBSTA = '*';
    private static final char EMPTY = '.';
    public char[][] rotateTheBox(char[][] box) {
        int m = box.length;
        int n = box[0].length;
        
        char[][] rslt = new char[n][m];
        for(int i = 0; i < m; i++){
            int empty = n-1;
            for(int j = n-1; j >= 0; j--){
                char elem = box[i][j];
                if (elem == OBSTA){
                    empty = j-1;
                } else if (elem == STONE){
                    box[i][j] = EMPTY;
                    box[i][empty] = STONE;
                    empty--;
                }
            }
        }
        
        for(int i = 0; i < m; i++){
            int tgtcol = m-1-i;
            for(int j = 0; j < n; j++){
                rslt[j][tgtcol] = box[i][j];
            }
        }
        return rslt;
    }
}