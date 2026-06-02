class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int n = landStartTime.length, m = waterStartTime.length;
        
        int earliestLandFinish = Integer.MAX_VALUE;
        int earliestWaterFinish = Integer.MAX_VALUE;
        int[] landFinish = new int[n];
        for(int i = 0; i < n; i++){
            landFinish[i] = landStartTime[i] + landDuration[i];
            earliestLandFinish = Math.min(earliestLandFinish, landFinish[i]);
        }

        int[] waterFinish = new int[m];
        for(int j = 0; j < m; j++){
            waterFinish[j] = waterStartTime[j] + waterDuration[j];
            earliestWaterFinish = Math.min(earliestWaterFinish, waterFinish[j]);
        }
        
        // let us look for earliest water finish after the earliest land finish
        int totfinish = Integer.MAX_VALUE;
        for(int j = 0; j < m; j++){
           
            int currWaterFinish = Math.max(waterStartTime[j],earliestLandFinish) + waterDuration[j];
            totfinish = Math.min(totfinish, currWaterFinish);
            
        }

        for(int i = 0; i < n; i++){
           
            int currLandFinish = Math.max(landStartTime[i],earliestWaterFinish) + landDuration[i];
            totfinish = Math.min(totfinish, currLandFinish);
            
        }
        return totfinish;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna