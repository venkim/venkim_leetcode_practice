class Solution {
    public int minCost(int n, int[] cuts) {
        Arrays.sort(cuts);
        Map<String,Integer> dp = new HashMap<>();
        return helper(0, n, cuts, dp);
    }
    private int helper(int lft, int rgt, int[] cuts, Map<String,Integer> dp){
        if (lft >= rgt) return 0;

        String key = lft + "$" + rgt;
        if (dp.containsKey(key)) 
            return dp.get(key);
        int rslt = Integer.MAX_VALUE;
        for(int i = 0; i < cuts.length; i++){
            if (cuts[i] <= lft || rgt <= cuts[i])
                continue;
            
            int curcost = (rgt - lft) + helper(lft, cuts[i], cuts, dp) +
                    helper(cuts[i], rgt, cuts, dp);
            rslt = Math.min(rslt, curcost);
        }
        if (rslt == Integer.MAX_VALUE){
            rslt = 0;
        }
        dp.put(key,  rslt);
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna