class Solution {
    // cannot handle frequent add -- so add all and come revers
    int qlen;
    public List<Boolean> getResults(int[][] queries) {
        int mx = 0; 
        this.qlen = queries.length;
        TreeSet<Integer> tset = new TreeSet<>();
        tset.add(0);
        for(int i = 0; i < qlen; i++){
            int[] qry = queries[i];
            int type = qry[0];
            int obsx = qry[1];
            if (type == 1){
                tset.add( obsx );
                mx = Math.max(mx, obsx);
            }
        }
        tset.add(mx);
        Fenwick fenins = new Fenwick(1 + mx);
        int prev = 0;
        for(int locx: tset){
            if (locx == 0) continue;
            fenins.update(locx, locx - prev);
            prev = locx;
        }

        List<Boolean> rslt = new ArrayList<>();
        for(int i = qlen - 1; i >= 0; i--){
            int[] q = queries[i];
            if (q[0] == 2){
                int locx = q[1];
                int sz = q[2];

                int prevVal = Optional.ofNullable(tset.lower(locx)).orElse(0);
                int maxSpace = fenins.query(prevVal);
                maxSpace = Math.max(maxSpace, locx - prevVal);
                rslt.add(0, maxSpace >= sz);
            } else {
                int x = q[1];
                int prevVal = Optional.ofNullable(tset.lower(x)).orElse(0);
                int nextVal = Optional.ofNullable(tset.higher(x)).orElse(0);
                fenins.update(nextVal, nextVal - prevVal);
                tset.remove(x);
            }
        }
        return rslt;
    }
    static class Fenwick {
        int[] fentree;
        int n;
        public Fenwick(int sz){
            this.n = 1 + sz;
            this.fentree = new int[1+n];
        }
        private int lsb(int u){
            return (u & (-u));
        }
        public void update(int idx, int val){
            idx += 1;
            for(int i = idx; i <= n; i += lsb(i)){
                fentree[i] = Math.max(val, fentree[i]);
            }
        }
        public int query(int idx){
            idx += 1;
            int val = 0;
            for(int i = idx; i > 0; i -= lsb(i)){
                val = Math.max(val, fentree[i]);
            }
            return val;
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna