class Solution {
    public int rob(int[] a) {
        int n = a.length;
        if (n == 1) return a[0];
        int s1 = simpleRob(a, 0, n-2);
        int s2 = simpleRob(a, 1, n-1);

        return Math.max(s1, s2);
    }
    private int simpleRob(int[] a, int lo, int hi){
       int prevRob = 0, prevNotRob = 0;
       int currRob = 0, currNotRob = 0;
       for(int i = lo; i <= hi; i++){
            currRob = Math.max(prevNotRob + a[i], prevRob);
            currNotRob = Math.max(prevNotRob, prevRob);

            prevRob = currRob;
            prevNotRob = currNotRob;
       }
        return Math.max(currRob, currNotRob);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna