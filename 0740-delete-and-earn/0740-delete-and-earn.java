class Solution {
    public int deleteAndEarn(int[] nums) {
        int maxelem = nums[0];
        Map<Integer,Integer> frqmap = new HashMap<>();
        for(int x: nums){
            frqmap.put(x, 1 + frqmap.getOrDefault(x, 0));
            maxelem = Math.max(maxelem, x);
        }

        Integer[] dp = new Integer[maxelem + 1];
        return helper(maxelem, frqmap, dp);
    }
    private int helper(int elem, Map<Integer,Integer> frqmap, Integer[] dp){
        if (elem == 0) return 0;
        if (elem == 1){
            return elem * frqmap.getOrDefault(elem, 0);
        }
        if (dp[elem] != null) return dp[elem];
        int take = elem * frqmap.getOrDefault(elem, 0) + helper(elem - 2, frqmap, dp);
        int notake = helper(elem - 1, frqmap, dp);
        dp[elem] = Math.max(take, notake);
        return dp[elem];
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna