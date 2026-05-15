class Solution {
    public double myPow(double x, int exp) {
        long n = exp;
        if (n < 0){
            x = 1/x;
            n = -exp;
        }
        return myPow2(x , n);
    }
    private double myPow2(double x, long n){
        if (n == 0) return 1;
        if (x == 1.0) return x;
        double halfPow = myPow2(x, n/2);
        if (n % 2 == 0){
            return halfPow * halfPow;
        } else {
            return halfPow * halfPow * x;
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna