class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int n = arr.length;
        if (n == 0)
            return new int[]{};
        int[][] arrpos = new int[n][2];
        for(int i = 0; i < n; i++){
            arrpos[i][0] = arr[i];
            arrpos[i][1] = i;
        }

        Arrays.sort(arrpos, (u, v)-> u[0] - v[0]);

        int[] rslt = new int[n];
        int rank = 1;
        rslt[ arrpos[0][1] ] = rank;
        for(int i = 1; i < n; i++){
            if (arrpos[i][0] == arrpos[i-1][0]){
                rslt[ arrpos[i][1] ] = rank;
            } else {
                rank += 1;
                rslt[ arrpos[i][1] ] = rank;
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna