class Solution {
    public int earliestFinishTime(int[] landStartTime, int[] landDuration, int[] waterStartTime, int[] waterDuration) {
        int landThenWater = doVisit(landStartTime, landDuration, waterStartTime, waterDuration);
        int waterThenLand = doVisit(waterStartTime,waterDuration,landStartTime,landDuration);
        return Math.min(landThenWater, waterThenLand);
    }
    private int doVisit(int[] sta1, int[] durn1, int[] sta2, int[] durn2){
        int earliestFinish = Integer.MAX_VALUE;
        for(int i = 0; i < sta1.length; i += 1){
            earliestFinish = Math.min(sta1[i] + durn1[i], earliestFinish);
        }

        int secondFinish = Integer.MAX_VALUE;
        for(int i = 0; i < sta2.length; i++){
            int curFinish = Math.max(earliestFinish, sta2[i]) + durn2[i];
            secondFinish = Math.min(secondFinish, curFinish);
        }
        return secondFinish;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna