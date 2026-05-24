class Solution {
    public double myPow(double x, int n) {
        long m = (long)n;
        if (m < 0){
            m = -1l * m;
            x = 1/x;
        }
        double rslt = 1.0;
        double curprod = x;
        while (m > 0){
            if (m % 2 == 1){
                rslt = rslt * curprod;
            }
            curprod = curprod * curprod;
            m /= 2;
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna