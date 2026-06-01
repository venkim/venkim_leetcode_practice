class Solution {
    public int minimumCost(int[] cost) {
        Arrays.sort(cost);
        int n = cost.length;
        int i = n-1;
        int mincost = 0;
        while (i >= 0){
            if (i >= 0){
                mincost += cost[i--];
            }
            if (i >= 0){
                if (i >= 0){
                    mincost += cost[i--];
                }
            }
            // the free candy
            i--;
        }
        return mincost;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna