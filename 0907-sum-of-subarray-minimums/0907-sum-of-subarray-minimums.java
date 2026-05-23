class Solution {
    private static final int MOD = (int)(1e9 + 7);
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        Deque<Integer> dq = new ArrayDeque<>();
        dq.addLast(-1);
        long rsltsum = 0;
        for(int i = 0; i <= n; i++){
            while (dq.peekLast() != -1 && 
             (i == n || arr[i] < arr[dq.peekLast()])){
               
                int curidx = dq.pollLast();
                int lftBound = dq.peekLast();
                int rgtBound = i;
                long curarrayCount = 1l * (curidx - lftBound) * (rgtBound - curidx);
                rsltsum = (rsltsum + curarrayCount * arr[curidx]) % MOD;
             }
             dq.addLast(i);
        }
        return (int)rsltsum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna