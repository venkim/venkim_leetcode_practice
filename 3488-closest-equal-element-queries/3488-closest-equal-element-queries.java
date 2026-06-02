class Solution {
    public List<Integer> solveQueries(int[] a, int[] queries) {
        int n = a.length, qlen = queries.length;
        int[] lft = new int[n];
        int[] rgt = new int[n];
        Map<Integer,Integer> posmap = new HashMap<>();
        for(int i = -1*n; i < n; i++){
            int idx = (i + n) % n;
            int elem = a[idx];
            if (i >= 0){
                lft[i] = posmap.getOrDefault(elem, i - n);
            }
            posmap.put(elem, i);
        }

        posmap.clear();
        for(int i = 2*n - 1; i >= 0; i--){
            int idx = (i + n) % n;
            int elem = a[idx];
            if (i < n){
                rgt[i] = posmap.getOrDefault(elem, i + n);
            }
            posmap.put(elem, i);
        }

        List<Integer> rslt = new ArrayList<>();
        for(int i = 0; i < qlen; i++){
            int x = queries[i];
            if (lft[x] == x - n){
                rslt.add( -1);
            } else {
                int res = Math.min( x - lft[x], rgt[x] - x);
                rslt.add(res);
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna