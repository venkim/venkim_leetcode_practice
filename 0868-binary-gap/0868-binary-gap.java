class Solution {
    public int binaryGap(int n) {
        int[] A = new int[32];
        int mask = 1;
        int idx = 0;
        for(int i = 0; i < 32; i++){
            if ( (n & mask) != 0 ){
                A[idx++] = i;
            }
            mask = mask << 1;
        }

        int maxdiff = 0;
        for(int i = 1; i < 32; i++){
            if (A[i] - A[i-1] > maxdiff){
                maxdiff = A[i] - A[i-1];
            }
        }
        return maxdiff;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna