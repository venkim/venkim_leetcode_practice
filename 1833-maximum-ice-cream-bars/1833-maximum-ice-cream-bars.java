class Solution {
    public int maxIceCream(int[] costs, int coins) {
        Arrays.sort(costs);
        int n = costs.length;
        int ix  = 0, tot = 0;
        while (ix < n){
            if (tot + costs[ix] <= coins){
                tot += costs[ix++];
            } else {
                break;
            }
        }
        return  ix;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna