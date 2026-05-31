class Solution {
    // this technique is called line sweep algorithm
    // saves the continuous propagation of additions
    public int minMoves(int[] nums, int limit) {
        int n = nums.length;
        int[] delta = new int[2*limit + 2];
        for(int i = 0; i < n/2; i++){
            int min = Math.min(nums[i], nums[n-1-i]);
            int max = Math.max(nums[i], nums[n-1-i]);

            delta[2] += 2;
            delta[1 + min] -= 1;
            delta[min + max] -= 1;
            delta[min + max + 1] += 1;
            delta[limit + max + 1] += 1;
        }

        int minops = n;
        int curops = 0;
        for(int csum = 2; csum <= 2 * limit; csum += 1){
            curops += delta[csum];
            minops = Math.min(minops, curops);
        }
        return minops;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna