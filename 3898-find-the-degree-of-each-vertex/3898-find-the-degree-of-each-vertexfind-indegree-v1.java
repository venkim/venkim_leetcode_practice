class Solution {
    public int[] findDegrees(int[][] matrix) {
        int n = matrix.length;
        int[] deg = new int[n];

        for(int i = 0; i < n; i += 1){
            int rslt = 0;
            for(int j = 0; j < n; j++){
                if (matrix[i][j] == 1){
                    rslt += 1;
                }
            }
            deg[i] = rslt;
        }
        return deg;
    }
}