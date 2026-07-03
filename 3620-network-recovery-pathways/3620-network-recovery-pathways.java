class Solution {
    // the definition of largest minimum-edge cost
    // and that if you dont find a edge-cost feasible
    // that means you have to try a lower cost 
    //     there if there exists an edge less than what you are 
    //     targeting for --tgt - then you have to return false
    //     that piece is what gives the binary search-ability
    //     also called monotonocity
    Map<Integer,List<int[]>> graph;
    public int findMaxPathScore(int[][] edges, boolean[] online, long k) {
        if (edges.length == 0 && online.length > 0) 
            return -1;
        int lo = Integer.MAX_VALUE;
        int hi = Integer.MIN_VALUE;
        int n = online.length;
        this.graph = new HashMap<>();
        for(int[] edge: edges){
            int src = edge[0];
            int dst = edge[1];
            int cost = edge[2];
            if (!online[src] || !online[dst])
                continue;
            graph.putIfAbsent(src, new ArrayList<>());
            graph.get(src).add(new int[]{dst, cost});
            lo = Math.min(lo, cost);
            hi = Math.max(hi, cost);
        }
        if (!feasible(lo, k, n))
            return -1;

        int rslt = hi;
        while (lo <= hi){
            int midcst = lo +(hi - lo)/2;
            if (feasible(midcst, k, n)){
                lo = midcst + 1;
                rslt = midcst;
            } else {
                hi = midcst - 1;
            }
        }
        return rslt;
    }
    // djikstra
    private boolean feasible(int tgt, long k, int n){
        // distance to each node from 0
        long[] dis = new long[n];
        Arrays.fill(dis, Long.MAX_VALUE);
        PriorityQueue<long[]> pq = new PriorityQueue<>(
            new Comparator<long[]>(){
                public int compare(long[] u, long[] v){
                    return Long.compare(u[0], v[0]);
                }
            }
        );
        // distance to origin is 0
        dis[0] = 0;
        pq.offer(new long[]{0, 0}); // [distance, node]
        while (!pq.isEmpty()){
            long[] cur = pq.poll();
            long curdis = cur[0];
            int curnode = (int)(cur[1]);

            if (curdis > k){
                return false;
            }
            if (curnode == n-1){
                return true;
            }
            if (curdis > dis[curnode]){
                continue;
            }
            if (!graph.containsKey(curnode))
                continue;
            for(int[] edge : graph.get(curnode)){
                int adjnode = edge[0];
                int adjcost = edge[1];
                if (adjcost < tgt)
                    continue;

                if (adjcost + curdis < dis[adjnode]){
                    dis[adjnode] = curdis + adjcost;
                    pq.offer(new long[]{curdis + adjcost, adjnode});
                }
            }
        }
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna