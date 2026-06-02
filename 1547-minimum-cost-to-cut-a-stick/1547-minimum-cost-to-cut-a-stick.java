class Solution {
    int n;
    public int minCost(int n, int[] cuts) {
        this.n = n;
        Map<String,Integer> costmap = new HashMap<>();
        return (int)helper(0, n, cuts, costmap);
    }
    private int helper(int lft, int rgt, int[] cuts, Map<String,Integer> costmap){
        if (lft >= rgt) return 0;
        String key = lft + "$" + rgt;
        if (costmap.containsKey(key)){
            return costmap.get(key);
        }
        int rslt = Integer.MAX_VALUE;
        for(int i = 0; i < cuts.length; i++){
            if (cuts[i] <= lft || rgt <= cuts[i])
                continue;
            int curcost = (rgt - lft) + helper(lft, cuts[i], cuts, costmap) + helper(cuts[i], rgt, cuts, costmap);
            rslt = Math.min(rslt, curcost);
        }
        if (rslt == Integer.MAX_VALUE)
            rslt = 0;
        
        costmap.put(key, rslt);
        return rslt;
    }

}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna