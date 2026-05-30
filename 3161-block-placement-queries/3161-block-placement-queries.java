class Solution {
    static class Fenwick {
        int[] fentree;
        int n;
        public Fenwick(int sz){
            this.n = 1 + sz;
            fentree = new int[1 + n];
        }
        public int query(int u){
            int rslt = 0;
            u += 1;
            while (u > 0){
                rslt = Math.max(rslt, fentree[u]);
                u -= lsb(u);
            }
            return rslt;
        }
        public void update(int u, int val){
            u += 1;
            while (u <= n){
                fentree[u] = Math.max(fentree[u], val);
                u += lsb(u);
            }
        }
        private int lsb(int u){
            return (u & (-u));
        }
    }
    public List<Boolean> getResults(int[][] queries) {
        int mx = 0;
        TreeSet<Integer> st = new TreeSet<>();
        st.add(0);
        st.add(mx);
        for(int[] query: queries){
            if (query[0] == 1){
                st.add( query[1] ); 
                mx = Math.max(mx, query[1]);
            }
        }
        Fenwick fenins = new Fenwick(1 + mx);
        int pre = 0;
        for(int x: st){
            if (x == 0) continue;
            fenins.update(x, x - pre);
            pre = x;
        }

        int qlen = queries.length;
        List<Boolean> rslt = new ArrayList<>();
        for(int i = qlen - 1; i >= 0; i--){
            int[] q = queries[i];
            if (q[0] == 2){
                int  x = q[1];
                int sz = q[2];

                int preVal = Optional.ofNullable( st.floor(x)).orElse(0) ;
                int maxSpace = fenins.query(preVal);
                maxSpace = Math.max(maxSpace, x - preVal);
                rslt.add(maxSpace >= sz);
            } else {
                int x = q[1];
                int preVal = Optional.ofNullable(st.lower(x)).orElse(0);
                int nxt = Optional.ofNullable(st.higher(x)).orElse(mx);
                fenins.update(nxt, nxt - preVal);
                st.remove(x);
            }
        }
        Collections.reverse(rslt);
        return rslt;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna