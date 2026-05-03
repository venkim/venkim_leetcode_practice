class Solution {
    // graph 
    // with directional is 0
    // reverse directional with cost 1
    // do a dfs - to find cost of node aynode 0
    //     then reroot on each node startin from 0
    Map<Integer, List<int[]>> graph;
    int[] rslt;
    boolean[] vis;
    public int[] minEdgeReversals(int n, int[][] edges) {
        graph = new HashMap<>();
        rslt = new int[n];
        vis = new boolean[n];

        buildGraph(edges);

        rslt[0] = dfs(0);

        // reroot with starting node as 0
        // from 0, reach out to adj edges and update their cost
        Arrays.fill(vis, false);
        reroot(0);
        return rslt;
    }
    private void reroot(int node){
        vis[node] = true;
        for(int[] neigh: graph.get(node)){
            int neighnode = neigh[0];
            int neighcost = neigh[1];
            if (!vis[neighnode]){
                if (neighcost == 0){
                    rslt[neighnode] = rslt[node] + 1;
                } else {
                    rslt[neighnode] = rslt[node] - 1;
                } 
                reroot(neighnode);
            }
        }
    }
    private int dfs(int curr){
        int rslt = 0;
        vis[curr] = true;
        for(int[] neigh: graph.get(curr)){
            int neighnode = neigh[0];
            int neighcost = neigh[1];
            if (vis[neighnode])
                continue;
            rslt += (neighcost + dfs(neighnode));
        }
        return rslt;
    }
    private void buildGraph(int[][] edges){
        for(int[] edge: edges){
            int src = edge[0];
            int dst = edge[1];
            // normal cost is zero -if correct direction.
            graph.putIfAbsent(src, new ArrayList<>());
            graph.get(src).add(new int[]{dst, 0});

            // positive cost to reverse
            graph.putIfAbsent(dst, new ArrayList<>());
            graph.get(dst).add(new int[]{src, 1});
        }
    }
}