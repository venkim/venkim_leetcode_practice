class Solution {
    public int consecutiveNumbersSum(int n) {
        int count = 0;
        int upper_limit = (int)(Math.sqrt(2*n));
        for(int k = 1; k <= upper_limit; ++k){
            n -= k;
            if (n % k == 0)
                count += 1;
        }   
        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna