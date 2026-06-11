class Solution {
    // 1 to n - tree - rooted at node 1
    // 2D edges [u, v] - indicates u and v have an undirectededge
    // all edges weight 0 - (assign a new wt 1 or 2)
    // cost of a path - is totl weight of all edges in the path
    // select any one node x at max depth - 
    private static final int MOD = (int)(1e9+7);
    int n;
    Map<Integer, List<Integer>>  graph;
    public int assignEdgeWeights(int[][] edges) {
        this.n = edges.length + 1;
        this.graph = new HashMap<>();
        for(int i = 1;i <= n; i++){
            graph.put(i, new ArrayList<>());
        }

        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];
            graph.get(u).add(v);
            graph.get(v).add(u);
        }
        int maxdep = dfs(1, -1);
        return qpow(2, maxdep - 1);
        
    }
    private int dfs(int x, int par){
        int maxdep = 0;
        for(int y: graph.get(x)){
            if (y == par) continue;
            maxdep = Math.max(maxdep, dfs(y, x) + 1);
        }
        return maxdep;
    }
    private int qpow(int x, int y){
        long res = 1;
        long base = x;
        while (y > 0){
            if ( (y & 1) == 1){
                res = (res * base) % MOD;
            }
            base = (base * base) % MOD;
            y >>= 1;
        }
        return (int)(res);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna