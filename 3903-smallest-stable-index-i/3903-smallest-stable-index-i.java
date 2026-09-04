class Solution {
    public int firstStableIndex(int[] a, int k) {
        int n = a.length;
        int[] maxlft = new int[n];
        maxlft[0] = a[0];
        
        // System.out.println("maxlft 0 " + maxlft[0]);

        for(int i = 1; i < n; i++){
            maxlft[i] = Math.max(maxlft[i-1], a[i]);
            // System.out.println("maxlft of " + i + " is " + maxlft[i]);
        }

        int[] minrgt = new int[n];
        minrgt[n-1] = a[n-1];
        for(int i = n-2; i >= 0; i--){
            minrgt[i] = Math.min(minrgt[i+1], a[i]);
            // System.out.println("minrgt of " + i + " is " + minrgt[i]);
        }

        for(int i = 0; i < n; i++){
            int insval = maxlft[i] - minrgt[i];
            // System.out.println("i = " + i + " maxlft i " + maxlft[i] + " minrgt i " + minrgt[i]);
            // System.out.println("insval = " + insval + " i = " + i);
            if (insval <= k){
                return i;
            }
        }
        return -1;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna