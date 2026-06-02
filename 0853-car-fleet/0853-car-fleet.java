class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = speed.length;
        int[][] spdpos = new int[n][2];
        for(int i = 0; i < n; i++){
            spdpos[i][0] = speed[i];
            spdpos[i][1] = position[i];
        }
        Arrays.sort(spdpos, new Comparator<int[]>(){
            public int compare(int[] u, int[] v){
                // sort by position closest to target 
                if (v[1] != u[1]){
                    return u[1] - v[1];
                } else {
                    return u[0] - v[0];
                }
            }
        });

        int numfleet = 1;
        double prevReachTime = 1.0*(target - spdpos[n-1][1]) / spdpos[n-1][0];

        for(int i = n-2; i >= 0; i--){
            double curReachTime = 1.0*(target - spdpos[i][1])/spdpos[i][0];
            if (curReachTime > prevReachTime){
                numfleet += 1;
            } 
            prevReachTime = Math.max(prevReachTime, curReachTime);
        }
        return numfleet;
       

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna