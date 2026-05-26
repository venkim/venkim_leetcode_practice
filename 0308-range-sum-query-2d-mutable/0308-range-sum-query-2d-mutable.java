class NumMatrix {
    int rows, cols;
    int[][] bit;
    
    
    public NumMatrix(int[][] matrix) {
        this.rows = matrix.length;
        this.cols = matrix[0].length;
        this.bit = new int[rows+1][cols+1];

        populateBIT(matrix);
    }
    
    public void update(int row, int col, int val) {
       int incr = val - sumRegion(row, col, row, col);
       updateBIT(row+1, col+1, incr);
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        row1++; col1++; row2++ ; col2++;
         
        int bigsum = queryBIT(row2 , col2);
        int smlsum = queryBIT(row1 - 1 , col1 - 1);
        int rsidsum = queryBIT(row2 , col1 - 1);
        int csidsum = queryBIT(row1 - 1, col2);
        return bigsum - rsidsum - csidsum + smlsum;
    }
    private void populateBIT(int[][] matrix){
        for(int i = 0; i < rows; i++){
            for(int j = 0; j < cols; j++){
                updateBIT(i + 1, j + 1, matrix[i][j]);
            }
        }
    }
    private int lsb(int u){
        return u & (-u);
    }
    private void updateBIT(int row, int col, int val){
        for(int i = row; i <= rows; i += lsb(i)){
            for(int j = col; j <= cols; j += lsb(j)){
                bit[i][j] += val;
            }
        }
    }
    private int queryBIT(int row, int col){
        int sum = 0;
        for(int i = row; i > 0; i -= lsb(i)){
            for(int j = col; j > 0; j -= lsb(j)){
                sum += bit[i][j];
            }
        }
        return sum;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * obj.update(row,col,val);
 * int param_2 = obj.sumRegion(row1,col1,row2,col2);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna