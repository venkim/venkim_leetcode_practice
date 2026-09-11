class Solution {
    public int totalNumbers(int[] digits) {
        int[] frq = new int[10];
        int rslt = 0;

        for(int dig: digits)
            frq[dig] += 1;
        // i for first digit - cannot be ZERO
        for(int i = 1; i < 10; i++){
            // j for second digit -- can be zero.
            for(int j = 0; j < 10; j++){
                // k for the last digit - has to be even
                for(int k = 0; k < 9; k += 2){
                    frq[i] -= 1;
                    frq[j] -= 1;
                    frq[k] -= 1;

                    if (frq[i] >= 0 && frq[j] >= 0 && frq[k] >= 0)
                        rslt += 1;
                    
                    frq[i] += 1;
                    frq[j] += 1;
                    frq[k] += 1;
                }
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna