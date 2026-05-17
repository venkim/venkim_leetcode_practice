class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length, xor = 0;

        for(int i = 0; i < n; i++){
            xor ^= nums[i];
        }
        for(int i = 1; i <= n; i++){
            xor ^= i;
        }
        // now xor contains both missing and dup
        int xor1 = 0, xor0 = 0;
        int rgtmostbit = xor & ~(xor - 1);
        for(int i = 0; i < n; i++){
            if ( (rgtmostbit & nums[i]) != 0){
                xor1 ^= nums[i];
            } else {
                xor0 ^= nums[i];
            }
        }
        for(int i = 1; i <= n; i++){
            if ((rgtmostbit & i) != 0){
                xor1 ^= i;
            } else {
                xor0 ^= i;
            }
        }

        for(int i = 0; i < n; i++){
            if (nums[i] == xor0){
                return new int[]{xor0, xor1};
            }
        }
        return new int[]{xor1, xor0};
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna