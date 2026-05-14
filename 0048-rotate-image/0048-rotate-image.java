class Solution {
    public void rotate(int[][] matrix) {
        transpose(matrix);
        reverse(matrix);
    }
    private void reverse(int[][] mat){
        int n = mat.length;
        for(int i = 0; i < n; i++){
            reverseRow(mat, i);
        }
    }
    private void reverseRow(int[][] mat, int row){
        int n = mat.length;
        int lo = 0, hi = n-1;
        while (lo < hi){
            int t = mat[row][lo];
            mat[row][lo] = mat[row][hi];
            mat[row][hi] = t;
            lo += 1;
            hi -= 1;
        }
    }
    private void transpose(int[][] mat){
        int n = mat.length;
        for(int i = 0; i < n; i++){
            for(int j = i+1; j < n; j++){
                exchange(mat, i, j);
            }
        }
    }
    private void exchange(int[][] mat, int i, int j){
        int t = mat[i][j];
        mat[i][j] = mat[j][i];
        mat[j][i] = t;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna