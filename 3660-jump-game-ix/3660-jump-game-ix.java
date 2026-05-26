class Solution {
    public int[] maxValue(int[] nums) {
        int n = nums.length;
        int[] lftGreater = new int[n];
        lftGreater[0] = nums[0];
        for(int i = 1; i < n; i++){
            lftGreater[i] = Math.max(lftGreater[i-1], nums[i]);
        }

        int[] rgtLesser = new int[n];
        rgtLesser[n-1] = nums[n-1];
        for(int i = n-2; i >= 0; i--){
            rgtLesser[i] = Math.min(rgtLesser[i+1], nums[i]);
        }

        int[] res = new int[n];
        res[n-1] = lftGreater[n-1];
        for(int i = n-2; i >= 0; i--){
            if (lftGreater[i] > rgtLesser[i+1]){
                res[i] = res[i+1];
            } else {
                res[i] = lftGreater[i];
            }
        }
        return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna