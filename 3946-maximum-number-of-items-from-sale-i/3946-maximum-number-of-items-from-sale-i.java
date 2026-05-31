class Solution {
    int[][] items;
    int n;
    Integer[][][] dp;
    int[] freecount;
    public int maximumSaleItems(int[][] items, int budget) {
        this.items= items;
        this.n = items.length;
        this.freecount = new int[n];
        this.dp = new Integer[n][budget + 1][2];
        computeFreeCount();
        return helper(0, budget, 0);
    }
    private int helper(int staidx, int remain, int isPrev){
        if (remain < 0) return 0;
        if (staidx >= n) return 0;
        if (dp[staidx][remain][isPrev] != null)
            return dp[staidx][remain][isPrev];
        
        int free = 0;
        if (isPrev == 0)
            free = freecount[staidx];
        int notake = helper(staidx + 1, remain, 0);
        int take = 0;
        if (remain >= items[staidx][1]){
            take = 1 + free + helper(staidx, remain - items[staidx][1], 1);
        }
        int rslt = Math.max(take, notake);
        dp[staidx][remain][isPrev] = rslt;
        return rslt;
    }
    private void computeFreeCount(){
        for(int i = 0; i < n; i++){
            int factori = items[i][0];
            int pricei = items[i][1];
            for(int j = 0; j < n; j++){
                if (i == j) continue;
                int factorj = items[j][0];
                int pricej = items[j][1];
                if (factorj % factori == 0){
                    freecount[i] += 1;
                }
            }
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna