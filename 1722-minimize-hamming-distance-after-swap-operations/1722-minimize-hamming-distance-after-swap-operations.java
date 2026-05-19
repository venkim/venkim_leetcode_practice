class Solution {
    static class DSU {
        int[] id;
        int[] sz;
        int n;
        public DSU(int n){
            this.n = n;
            this.id = new int[n];
            this.sz = new int[n];
            for(int i = 0; i < n; i++){
                id[i] = i;
                sz[i] = 1;
            }
        }
        public int find(int u){
            while (u != id[u]){
                u = id[u];
            }
            return u;
        }
        public boolean connect(int u, int v){
            int paru = find(u);
            int parv = find(v);
            if (paru == parv) return false;
            if (sz[paru] > sz[parv]){
                sz[paru] += sz[parv];
                id[parv] = paru;
            } else {
                sz[parv] += sz[paru];
                id[paru] = parv;
            }
            return true;
        }
    }
    public int minimumHammingDistance(int[] source, int[] target, int[][] allowedSwaps) {
        int n = source.length;
        DSU dsu = new DSU(n);
        for (int[] swap: allowedSwaps){
            int u = swap[0];
            int v = swap[1];
            dsu.connect(u, v);
        }       

        Map<Integer, Map<Integer,Integer>> swapgroups = new HashMap<>();
        for(int i = 0; i < n; i++){
            int pari = dsu.find(i);
            swapgroups.putIfAbsent(pari, new HashMap<>());
            Map<Integer,Integer> cntmap = swapgroups.get(pari);
            cntmap.put(source[i], 1 + cntmap.getOrDefault(source[i], 0));
        }
        int hamdist = 0;
        // now we have the groups and frquency of elemnts in group
        // scan the target now and see if matches
        for(int i = 0; i < n; i++){
            int root = dsu.find(i);
            Map<Integer,Integer> frq = swapgroups.get(root);
            if (frq.containsKey(target[i]) && 
                frq.getOrDefault(target[i], 0) > 0){
                frq.put(target[i], frq.get(target[i]) - 1);
            } else {
                hamdist += 1;
            }
        }
        return hamdist;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna