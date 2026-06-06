class Solution {
    public int[] leftRightDifference(int[] a) {
        int n = a.length;
        if (n == 1) return new int[]{0};
        int[] cumsum = new int[n];
        cumsum[0] = a[0];
        for(int i = 1; i < n; i++){
            cumsum[i] = cumsum[i-1] + a[i];
        }

        int[] rslt = new int[n];
        rslt[0] = Math.abs(cumsum[n-1] - a[0]);
        rslt[n-1] = Math.abs(cumsum[n-2]);
        for(int i = 1; i < n - 1; i++){
            int lftsum = cumsum[i-1];
            int rgtsum = cumsum[n-1] - cumsum[i];
            rslt[i] = Math.abs(rgtsum - lftsum);
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna