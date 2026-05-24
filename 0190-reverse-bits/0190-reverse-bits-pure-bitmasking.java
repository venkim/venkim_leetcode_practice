class Solution {
    public int reverseBits(int n) {
        int val = 0;
        int i = 0;
        while (i <= 31){
            int rem = n % 2;
            val = val * 2 + rem;
            if (i < 31){
                n = n >> 1;
            }
            i += 1;
        }
        return val;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna