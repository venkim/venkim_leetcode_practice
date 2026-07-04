class Solution {
    Map<Integer,List<int[]>> graph;
    public int minScore(int n, int[][] roads) {
        graph = new HashMap<>();
        int rslt = Integer.MAX_VALUE;
        for(int[] road: roads){
            int u = road[0];
            int v = road[1];
            int wgt = road[2];
            graph.putIfAbsent(u, new ArrayList<>());
            graph.get(u).add(new int[]{v, wgt});
            graph.putIfAbsent(v, new ArrayList<>());
            graph.get(v).add(new int[]{u, wgt});
            rslt = Math.max(rslt, wgt);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<int[]>(
            new Comparator<int[]>(){
                public int compare(int[] u, int[] v){
                    return u[0] - v[0];
                }
            }
        );
        pq.offer(new int[]{rslt, 1});
        Set<Integer> vis = new HashSet<>();
        vis.add(0);

        while (!pq.isEmpty()){
            int[] cur = pq.poll();
            int curwgtx = cur[0];
            int curnode = cur[1];
            if (!graph.containsKey(curnode))
                continue;
            for(int[] adjnodewgt : graph.get(curnode)){
                int adjnode = adjnodewgt[0];
                int adjwgtx = adjnodewgt[1];
                rslt = Math.min(rslt, adjwgtx);
 
                if (vis.add(adjnode)){
                    pq.offer(new int[]{adjwgtx, adjnode});
                }
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna