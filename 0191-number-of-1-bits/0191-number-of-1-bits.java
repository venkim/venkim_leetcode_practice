class Solution {
    public int hammingWeight(int n) {
        int hwgt = 0;
        while (n > 0){
            hwgt += 1;
            n = n & (n-1);
        }
        return hwgt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna