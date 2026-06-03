class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int landThenWater = helper(landStartTime, landDuration, 
                    waterStartTime, waterDuration);
        int waterThenLand = helper(waterStartTime, waterDuration,
                    landStartTime, landDuration);
        return Math.min(landThenWater, waterThenLand);
        
    }
    private int helper(int[] start1, int[] duration1, int[] start2, int[] duration2){
        int earliestFinish1 = Integer.MAX_VALUE;
        for(int i = 0; i < start1.length; i++){
            earliestFinish1 = Math.min(start1[i] + duration1[i], earliestFinish1);
        }
        int totalFinish2 = Integer.MAX_VALUE;
        for(int j = 0; j < start2.length; j++){
            int curFinish2 = Math.max(earliestFinish1, start2[j]) + duration2[j];
            totalFinish2 = Math.min(totalFinish2, curFinish2);
        }
        return totalFinish2;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna