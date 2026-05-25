class Solution {
    static class DUF {
        int n;
        int[] id, sz;
        int numcomps;
        DUF(int n){
            this.n = n;
            this.id = new int[n];
            this.sz = new int[n];
            this.numcomps = n;
            
            for(int i = 0; i < n; i++){
                this.sz[i] = 1;
                this.id[i] = i;
            }
        }
        private int find(int u){
            while (id[u] != u){
                u = id[u];
            }
            return u;
        }
        private boolean union(int u, int v){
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
            numcomps -= 1;
            return true;
        }
    }
    int n;
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        this.n = n;
        int numedges = edges.length;
        int[][] medges = new int[numedges][4];
        for(int i = 0; i < numedges; i++){
            medges[i][0] = edges[i][0];
            medges[i][1] = edges[i][1];
            medges[i][2] = edges[i][2];
            medges[i][3] = i;
        }
        Arrays.sort(medges, new Comparator<int[]>(){
            public int compare(int[] u, int[] v){
                return u[2] - v[2];
            }
        });

        int mincost = buildMST(n, medges, -1, -1);
        System.out.println("mincost = " + mincost);

        List<Integer> criticals = new ArrayList<>();
        List<Integer> pseudos = new ArrayList<>();

        for(int i = 0; i < medges.length; i++){
            int costwithout = buildMST(n, medges, -1, i);
            System.out.println("costwithout = " + costwithout);
            if (costwithout > mincost){
                criticals.add(medges[i][3]);
            } else {
                int costwith = buildMST(n, medges, i, -1);
                System.out.println("costwith = " + costwith);
                if (costwith == mincost){
                    pseudos.add( medges[i][3] );
                }
            }
        }
        return Arrays.asList(criticals, pseudos);
    }
    private int buildMST(int n, int[][] medges, int pick, int skip){
        int rslt = 0;
        DUF dufins = new DUF(n);
        if (pick != -1){
            int[] edge = medges[pick];
            int src = edge[0];
            int dst = edge[1];
            int tcost = edge[2];
            int idx = edge[3];
            dufins.union(src, dst);
            rslt += tcost;
        }

        for(int i = 0; i < medges.length; i++){
            int[] edge = medges[i];
            int src = edge[0];
            int dst = edge[1];
            int tcost = edge[2];
            int idx = edge[3];
            if (skip == i){
                continue;
            }
            if (dufins.union(src, dst)){
                rslt += tcost;
            }
        }
        return dufins.numcomps == 1 ? rslt : Integer.MAX_VALUE;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna