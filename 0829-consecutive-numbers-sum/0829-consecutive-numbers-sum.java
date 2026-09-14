class Solution {
    // consecutive sum of k numbers is
    // k * (k+1)/2  
    // so if k*(k+1) /2 == n
    // the k^2 + k = 2*n
    // max value of k is Math.sqrt ( 2*n)
    public int consecutiveNumbersSum(int n) {
        int rslt = 0, upper_limit = (int)(Math.sqrt(2*n));
        for(int i = 1; i <= upper_limit; i++){
            n -= i;
            if (n % i == 0){
                rslt += 1;
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna