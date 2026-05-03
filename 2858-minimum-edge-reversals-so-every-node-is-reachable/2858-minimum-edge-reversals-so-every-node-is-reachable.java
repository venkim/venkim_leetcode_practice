class Solution {
    // first build graph
    // edges with cost ZERO, reverse edges with cost 1
    // then find cost to reach all nodes from 0
    // reroot from 0 for other nodes
    // valid tree so num edges = n - 1
    //  node ---> (cost, node)
    Map<Integer,List<int[]>> graph;
    int n;
    int[] rslt;
    public int[] minEdgeReversals(int n, int[][] edges) {
        this.n = n;
        graph = new HashMap<>();
        buildGraph(edges);

        this.rslt = new int[n];
        boolean[] vis = new boolean[n];
        rslt[0] = dfs(0, vis);

        Arrays.fill(vis, false);
        reroot(0 , vis);
        return rslt;
    }
    private void reroot(int curr, boolean[] vis){
        vis[curr] = true;
        for(int[] neigh: graph.get(curr)){
            int cost = neigh[0];
            int adjn = neigh[1];
            if (!vis[adjn]){
                if (cost == 0){
                    rslt[adjn] = 1 + rslt[curr];
                } else {
                    rslt[adjn] = rslt[curr] - 1;
                }
                reroot(adjn, vis);
            }
        }
    }
    private int dfs(int root, boolean[] vis){
        int rslt = 0;
        vis[root] = true;
        for(int[] neigh: graph.get(root)){
           
            int cost = neigh[0];
            int adjn = neigh[1];
            if (vis[adjn]) 
                continue;
            rslt += cost + dfs(adjn, vis); 
        }
        return rslt;
    }
    private void buildGraph(int[][] edges){
        for(int i = 0; i < n; i++){
            graph.put(i, new ArrayList<int[]>());
        }
        int edgelen = edges.length;
        for(int[] edge: edges){
            int src = edge[0];
            int dst = edge[1];
            graph.get(src).add(new int[]{0, dst});
            graph.get(dst).add(new int[]{1, src});
        }
    }
}