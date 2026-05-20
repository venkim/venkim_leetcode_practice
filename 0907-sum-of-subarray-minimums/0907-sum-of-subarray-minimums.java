class Solution {
    private static int MOD = (int)(1e9+7);
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        long rslt = 0;
        Stack<Integer> stk = new Stack<>();
        stk.push(-1);
        for(int i = 0; i <= n; i++){
            while (stk.peek() != -1 && 
                (i == n || arr[stk.peek()]  >= arr[i]) ){
                    int curidx = stk.pop();
                    int lftBound = stk.peek();
                    int rgtBound = i;
                    long cntAdd = 1l*(rgtBound - curidx) * (curidx - lftBound) * arr[curidx];
                    rslt = (rslt + cntAdd) % MOD;
            }
            stk.push(i);
        }
        return (int)(rslt);
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna