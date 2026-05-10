class Solution {
    int n;
    private static final char DOT = '.';
    public boolean isValidSudoku(char[][] board) {
        this.n = 9;
        int[] rowpresence = new int[n];
        int[] colpresence = new int[n];
        int[] boxpresence = new int[n];

        for(int i = 0; i < 9; i++){
            for(int j = 0; j < 9; j++){
                char digit = board[i][j];
                if (digit == DOT){
                    continue;
                }
                int val = (digit - '0');
                int valmask = (1 << val);

                if ( (rowpresence[i] & valmask) != 0){
                    return false;
                }
                rowpresence[i] |= valmask;

                if ( (colpresence[j] & valmask) != 0){
                    return false;
                }
                colpresence[j] |= valmask;

                int boxid = (i/3)*3 + (j/3);
                if ( (boxpresence[boxid] & valmask) != 0){
                    return false;
                }
                boxpresence[boxid] |= valmask; 
            }
        }
        return true;
    }
}