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
                    return v[1] - u[1];
                } else {
                    return v[0] - u[0];
                }
            }
        });

        int numFleets = 1;
        double time2Target = (target - spdpos[0][1])/(1.0*spdpos[0][0]);
        double prev2Target = time2Target;
        for(int i = 1; i < n; i++){
            double curtime2Target = (target - spdpos[i][1]) / (1.0*spdpos[i][0]);
            if (curtime2Target > prev2Target){
                numFleets += 1;
            }
            prev2Target = Math.max(prev2Target, curtime2Target);
        }
        return numFleets;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna