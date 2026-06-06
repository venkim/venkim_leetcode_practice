class Solution {
    public int[] leftRightDifference(int[] a) {
        int n = a.length;
        int[] lftsum = new int[n];
        lftsum[0] = 0;
        for(int i = 1; i < n; i++){
            lftsum[i] = lftsum[i-1] + a[i-1];
        }
        int[] rgtsum = new int[n];
        rgtsum[n-1] = 0;
        for(int i = n-2; i >= 0; i--){
            rgtsum[i] = rgtsum[i+1] + a[i+1];
        }
        int[] rslt = new int[n];
        for(int i = 0; i < n; i++){
            rslt[i] = Math.abs(lftsum[i] - rgtsum[i]);
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna