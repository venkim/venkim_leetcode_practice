class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        int[][] spdpos = new int[n][2];
        for(int i = 0; i < n; i++){
            spdpos[i][0] = speed[i];
            spdpos[i][1] = position[i];
        }

        Arrays.sort(spdpos, new Comparator<int[]>(){
            public int compare(int[] u, int[] v){
                // arrange the cars by farthest position (closest to target)
                return v[1] - u[1];
            }
        });

        int numFleets = 1;
        double timeToTarget = (target - spdpos[0][1])/(1.0*spdpos[0][0]);
        double prevToTarget = timeToTarget;
        for(int i = 1; i < n; i++){
            timeToTarget = (target - spdpos[i][1])/(1.0*spdpos[i][0]);
            if (timeToTarget > prevToTarget){
                numFleets += 1;
                prevToTarget = timeToTarget;
            }
        }
        return numFleets;
    }
}