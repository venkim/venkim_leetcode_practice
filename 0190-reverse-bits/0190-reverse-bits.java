class Solution {
    public int reverseBits(int n) {
        int val = 0, mask = 1;
        for(int i = 0; i < 31; i++){
            int rem = n & mask;
            val = val | rem;
            val = val << 1;
            n = n >> 1;
        }
        return val;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna