class Solution {
    // create the fenwick tree with all of it and
    // process it from reverse (back to front)
    int qlen, n;
    public List<Boolean> getResults(int[][] queries) {
        this.qlen = queries.length;
        int mx = 0;
        TreeSet<Integer> tset = new TreeSet<>();
        tset.add(0);
        for(int i = 0; i < qlen; i++){
            int[] q = queries[i];
            if (q[0] == 1){
                tset.add(q[1]);
                mx = Math.max(mx, q[1]);
            }
        }
        tset.add(mx);

        Fenwick fenins = new Fenwick(1 + mx);
        int prev = 0;
        for(int x : tset){
            if (x == 0) continue;
            fenins.update(x, x - prev);
            prev = x;
        }

        List<Boolean> rslt = new ArrayList<>();
        for(int i = qlen - 1; i >= 0; i--){
            int[] q = queries[i];
            if (q[0] == 2){
                int  x = q[1];
                int sz = q[2];

                int prevVal = Optional.ofNullable(tset.floor(x)).orElse(0);
                int maxSpace = fenins.query(prevVal);
                maxSpace = Math.max(maxSpace, x - prevVal);
                rslt.add(maxSpace >= sz);
            } else {
                int x = q[1];

                int prevVal = Optional.ofNullable(tset.lower(x)).orElse(0);
                int nextVal = Optional.ofNullable(tset.higher(x)).orElse(0);
                fenins.update(nextVal, nextVal - prevVal);
                tset.remove( x );
            }
        }
        Collections.reverse( rslt );
        return rslt;
    }
    static class Fenwick {
        int n;
        int[] fentree;
        public Fenwick(int sz){
            this.n = 1 + sz;
            fentree = new int[1 + n];
        }
        private int getLsb(int u){
            return (u & (-u));
        }
        public void update(int i, int val){
            i += 1;
            while (i <= n){
                fentree[i] = Math.max(val, fentree[i]);
                i += getLsb(i);
            }
        }
        private int query(int u){
            int max = 0;
            u += 1;
            while (u > 0){
                max = Math.max(max, fentree[u]);
                u -= getLsb(u);
            }
            return max;
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna