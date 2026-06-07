class Solution {
    static class Fenwick {
        int n;
        int[] fentree;
        public Fenwick(int sz){
            this.n = 1 + sz;
            fentree = new int[1+n];
        }
        private int lsb(int u){
            return (u & (-u));
        }
        public int query(int u){
            u += 1;
            int sum = 0;
            while (u > 0){
                sum = Math.max(sum, fentree[u]);
                u -= lsb(u);
            }
            return sum;
        }
        public void update(int u, int val){
            u += 1;
            while (u <= n){
                fentree[u] = Math.max(val, fentree[u]);
                u += lsb(u);
            }
        }
    }
    int qlen;
    public List<Boolean> getResults(int[][] queries) {
        int qlen = queries.length;
        TreeSet<Integer> tset = new TreeSet<>();
        int mx = 0;
        tset.add(0);        // obstacle at 0
        for(int i = 0; i < qlen; i++){
            int[] q = queries[i];
            if (q[0] == 1){
                // build obstacle
                mx = Math.max(mx, q[1]);
                tset.add( q[1] );
            }
        }
        Fenwick fenins = new Fenwick(1 + mx);
        // using this treeset add the longest block available
        int prev = 0;
        for(int key: tset){
            int availspc = key - prev;
            fenins.update(key, availspc);
            prev = key;
        }

        List<Boolean> rslt = new ArrayList<>();
        // now that all the obstacles are placed
        // scan the queries from the back to front.
        for(int i = qlen - 1; i >= 0; i--){
            int[] q = queries[i];
            if (q[0] == 2){
                int x  = q[1];
                int sz = q[2];

                int prevx = Optional.ofNullable( tset.lower(x) ).orElse(0);
                int maxspc = x - prevx;
                maxspc = Math.max(maxspc, fenins.query(prevx));
                rslt.add(0, (maxspc >= sz ? true: false) );
            } else {
                // remove that obstacle -- as we travel from back
                int x = q[1];
                int nextx = Optional.ofNullable( tset.higher(x)).orElse(0);
                int prevx = Optional.ofNullable( tset.lower(x) ).orElse(0);
                fenins.update(nextx, nextx - prevx);
                tset.remove( x );
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna