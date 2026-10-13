class Solution {
    private static final int MOD = (int)(1e9+7);
    public int maxSum(List<Integer> nums, int k) {
        int[] frq = new int[32];
        for(int x: nums){
            countBits(x, frq);
        }

        long sumsq = 0;
        while (k > 0){
            int x = construct(frq);
            if (x == 0) break;
            sumsq += 1l*x*x;
            sumsq %= MOD;
            k -= 1;
        }
        return (int)sumsq;
    }
    private int construct(int[] frq){
        int x = 0;
        for(int i = 31; i >= 0; i--){
            if (frq[i] >= 1){
                x |= (1 << i);
                frq[i] -= 1;
            }
        }
        return x;
    }
    private void countBits(int x, int[] frq){
        int idx = 0;
        while (x > 0){
            int rem = x % 2;
            x >>= 1;
            if (rem == 1){
                frq[idx] += 1;
            }
            idx += 1;
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna