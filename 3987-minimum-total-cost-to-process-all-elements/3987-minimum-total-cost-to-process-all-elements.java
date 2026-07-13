class Solution {
    public int minimumCost(int[] A, int k) {
        long s = 0, mod = 1000000007;
        for (int a : A)
            s += a;
        long x = (s + k - 1) / k % mod;
        return (int) ((x - 1) * x / 2 % mod);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna