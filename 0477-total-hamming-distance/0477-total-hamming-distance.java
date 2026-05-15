class Solution {
    public int totalHammingDistance(int[] nums) {
        int[] cnt = new int[32];
        int rslt = 0, n = nums.length;
       
        for(int j = 0; j < 32; j++){
            for(int i = 0; i < n; i++){
                if ((nums[i] & (1 << j)) != 0){
                    cnt[j] += 1;
                }
            }
            rslt += cnt[j] * (n - cnt[j]);
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna