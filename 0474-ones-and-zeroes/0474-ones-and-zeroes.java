class Solution {
    // m zeros and n ones
    String[] strs;
    int len;
    public int findMaxForm(String[] strs, int m, int n) {
        this.len = strs.length;
        this.strs = strs;
        // state is determined by number of zero, one and index of array
        Integer[][][] dp = new Integer[len][m+1][n+1];
        // helper returns number of array elements chosen
        return helper(0, m, n, dp);
    }
    private int helper(int idx, int numzeros, int numones, Integer[][][] dp){
        if (idx == len) return 0;

        if (dp[idx][numzeros][numones] != null)
            return dp[idx][numzeros][numones];

        int rslt = 0;
        int[] cnt = getCount(idx);
        int take = 0, notake = 0;
        if (numzeros >= cnt[0] && numones >= cnt[1]){
            take = 1 + helper(idx + 1, numzeros - cnt[0], numones - cnt[1], dp);
        }
        notake = helper(idx + 1, numzeros, numones, dp);
        dp[idx][numzeros][numones] = Math.max(take, notake);
        return dp[idx][numzeros][numones];
    }
    private int[] getCount(int u){
        String s = strs[u];
        int[] cnt = new int[2];
        for(char chq: s.toCharArray()){
            cnt[chq - '0']++;
        }
        return cnt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna