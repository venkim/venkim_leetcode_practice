class Solution {
    public int minimumDistance(int[] a) {
        int n = a.length;
        int[] next = new int[n];
        Arrays.fill(next, -1);
        Map<Integer,Integer> posmap = new HashMap<>();
        for(int i = n-1; i >= 0; i--){
            if (posmap.containsKey(a[i])){
                next[i] = posmap.get(a[i]);
            }
            posmap.put(a[i], i);
        }

        int rslt = Integer.MAX_VALUE;
        // (i - j )  + (j - k ) + (i - k)
        // 2i - 2k and when u take abs() it is 2*(k - i)
        for(int i = 0; i < n; i++){
            if (next[i] != -1){
                int scnd = next[i];
                if (next[scnd] != -1){
                    int thrd = next[scnd];
                    rslt = Math.min(2 * (thrd - i), rslt);
                }
            }
        }
        if (rslt == Integer.MAX_VALUE)
            return -1;
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna