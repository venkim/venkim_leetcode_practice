class Solution {
    int m, n;
    public int[][] imageSmoother(int[][] img) {
        int[][] rslt;
        this.m = img.length;
        this.n = img[0].length;
        rslt = new int[m][n];

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                rslt[i][j] = calc(i, j, img);
            }
        }
        return rslt;
    }
    private int calc(int u, int v, int[][] img){
        int total = 0;
        int numcells = 0;
        for(int i = u-1; i <= u+1; i++){
            for(int j = v-1; j <= v+1; j++){
                int[] pt = new int[]{i, j};
                if (!isValid(pt))
                    continue;
                total += img[pt[0]][pt[1]];
                numcells++;
            }
        }
        return (total / numcells);
    }
    private boolean isValid(int[] pt){
        if (pt[0]< 0 || pt[0] >= m ||
            pt[1] < 0 || pt[1] >= n )
            return false;
        return true;
    }
}