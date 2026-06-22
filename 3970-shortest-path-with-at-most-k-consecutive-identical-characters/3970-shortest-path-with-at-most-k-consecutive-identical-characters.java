class Solution {
    public int shortestPath(int n, int[][] edges, String labels, int k) {
        long INF = Long.MAX_VALUE/4;

        Map<Integer, List<int[]>> graph = new HashMap<>();
        for(int i = 0; i < n; i++){
            graph.put(i, new ArrayList<>());
        }
        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];
            graph.get(u).add(new int[]{v,w});
        }

        // state for each node with reserve
        long[][] dist = new long[n][1+k];
        for(long[] row: dist){
            Arrays.fill(row, INF);
        }

        // [distance, node, count] is the entry that is kept track of
        PriorityQueue<long[]> pq = 
            new PriorityQueue<>(
                new Comparator<long[]>(){
                    public int compare(long[] u, long[] v){
                        return Long.compare(u[0], v[0]); 
                    }
                }
            );
        dist[0][1] = 0;
        pq.offer(new long[]{0, 0, 1});
        while (!pq.isEmpty()){
            long[] cur = pq.poll();
            long d = cur[0];
            int u = (int)(cur[1]);
            int run = (int)(cur[2]);

            if (d != dist[u][run])
                continue;
            
            for(int[] vec : graph.get(u)){
                int v = vec[0], w = vec[1];
                int newRun = (labels.charAt(v) == labels.charAt(u)) ? run + 1: 1;
                if (newRun > k) continue;

                if (dist[v][newRun] > d + w){
                    dist[v][newRun] = d + w;
                    pq.offer(new long[]{dist[v][newRun], v, newRun});
                } 
            }
        }
        
        long rslt = INF;
        for(int i = 1; i <= k; i++){
            rslt = Math.min(rslt, dist[n-1][i]);
        }
        return rslt == INF ? -1 : (int)(rslt);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna