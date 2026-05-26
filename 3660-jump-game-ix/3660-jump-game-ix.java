class Solution {
    
    public int[] maxValue(int[] a) {
        int n = a.length;
        int[] lftgreater = new int[n];
        lftgreater[0] = a[0];    
        for(int i = 1; i < n; i++){
            lftgreater[i] = Math.max(lftgreater[i-1], a[i]);
        }

        int[] rgtlesser = new int[n];
        rgtlesser[n-1] = a[n-1];
        for(int i = n-2; i >= 0; i--){
            rgtlesser[i] = Math.min(rgtlesser[i+1], a[i]);
        }

        int[] rslt = new int[n];
        rslt[n-1] = lftgreater[n-1];
        for(int i = n-2; i >= 0; i--){
            if (lftgreater[i] > rgtlesser[i+1]){
                rslt[i] = rslt[i+1];
            } else {
                rslt[i] = lftgreater[i];
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna