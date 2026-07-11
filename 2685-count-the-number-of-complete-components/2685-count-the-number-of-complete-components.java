class Solution {
    // DSU and check if connected
    static class DSU {
        int[] id, sz;
        int n, comps;
        public DSU(int n){
            this.n = n;
            this.id = new int[n];
            this.sz = new int[n];
            for(int i = 0; i < n; i++){
                id[i] = i;
                sz[i] = 1;
            }
            this.comps = n;
        }

        public int find(int u){
            while (id[u] != u)
                u = id[u];
            return u;
        }

        public boolean union(int u, int v){

            int paru = find(u);
            int parv = find(v);
            if (paru == parv)
                return false;
            if (sz[paru] > sz[parv]){
                id[parv] = paru;
                sz[paru] += sz[parv];
            } else {
                id[paru] = parv;
                sz[parv] += sz[paru];
            }
            comps -= 1;
            return true;
        }
        public int getComps(){
            return comps;
        }
    }
    int n;
    public int countCompleteComponents(int n, int[][] edges) {
        Set<String> edgeSet = new HashSet<>();
        DSU dsuins = new DSU(n);
        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];
            dsuins.union(u, v);
            edgeSet.add(u+"$"+v);
            edgeSet.add(v+"$"+u);
        }
        
        Map<Integer,List<Integer>> connmap = new HashMap<>();
        for(int i = 0; i < n; i++){
            int paru = dsuins.find(i);
            connmap.putIfAbsent(paru, new ArrayList<>());
            connmap.get(paru).add(i);
        }
        
        int rslt = 0;
        for(Integer vert: connmap.keySet()){
            List<Integer> verts = connmap.get(vert);

            boolean connected = true;
            for(int i = 0; i < verts.size(); i++){
                int u = verts.get(i);
                for(int j = i+1; j < verts.size(); j++){
                    int v = verts.get(j);
                    if (!edgeSet.contains(u+"$"+v) || !edgeSet.contains(v+"$"+u)){
                        connected = false;
                        break;
                    }
                }
            }
            if (connected){
                rslt += 1;
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna