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
        DSU dsuins = new DSU(n);
        for(int[] allowed: allowedSwaps){
            int u = allowed[0];
            int v = allowed[1];
            dsuins.connect(u, v);
        }
        int slen = source.length, tlen = target.length;

        // for each parent in dsuins - have a map from number to frequency of that number
        Map<Integer, Map<Integer,Integer>> swapFreq = new HashMap<>();
        for(int i = 0; i < slen; i++){
            int pari = dsuins.find(i);
            swapFreq.putIfAbsent(pari, new HashMap<>());
            Map<Integer,Integer> frqmap = swapFreq.get(pari);
            frqmap.put(source[i], 1 + frqmap.getOrDefault(source[i], 0));
        }
        int rslt = 0;
        // now scan through the target and see the hamming distance
        for(int i = 0; i < tlen; i++){
            int telem = target[i];
            int pari = dsuins.find(i);
            Map<Integer,Integer> frqmap = swapFreq.get(pari);
            if (frqmap.containsKey(telem) && frqmap.get(telem) > 0){
                frqmap.put(telem, frqmap.get(telem) - 1);
            } else {
                rslt += 1;
            }
        }
    
          
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna