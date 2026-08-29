class Solution {
    public int maxValidSplits(int[] nums) {
        int n = nums.length;
        if (n == 1) return 0;

        int max = getMaxCount(nums, n);
        for(int i = 0; i < n; i++){
            int[] tmp = new int[n-1];
            for(int j = 0, idx = j; j < n; j++){
                if (j == i) continue;
            
                tmp[idx++] = nums[j];
            }
            max = Math.max(max, getMaxCount(tmp, n-1));
        }
        return max;
    }
    private int getMaxCount(int[] nums,int n){
        int[] pfx = new int[n];
        int[] sfx = new int[n];

        pfx[0] = nums[0];
        sfx[n-1] = nums[n-1];
        for(int i = 1; i < n; i++){
            pfx[i] = gcd(pfx[i-1], nums[i]);
        }
        for(int i = n-2; i > 0; i--){
            sfx[i] = gcd(sfx[i+1], nums[i]);
        }
        int cnt = 0;
        for(int i = 0; i < n-1; i++){
            if (pfx[i] == sfx[i+1])
                cnt += 1;
        }
        return cnt;
    }
    private int gcd(int u, int v){
        if (u == 0) return v;
        if (u > v) return gcd(v, u);
        return gcd(v % u, u);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna