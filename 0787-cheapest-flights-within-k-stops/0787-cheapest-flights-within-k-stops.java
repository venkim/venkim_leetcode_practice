class Solution {
    Map<Integer, List<int[]>> graph;
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        graph = new HashMap<>();
        for(int[] flt :flights){
            int srcx = flt[0];
            int dstx = flt[1];
            int costx = flt[2];
            graph.putIfAbsent(srcx, new ArrayList<>());
            graph.get(srcx).add(new int[]{dstx,costx});
        }

        int[] stops = new int[n];
        Arrays.fill(stops, Integer.MAX_VALUE);
       
        // [dist_from_src_node, node, numstops]
        PriorityQueue<int[]> pq = new PriorityQueue<int[]>(
            new Comparator<int[]>(){
                public int compare(int[] u, int[] v){
                    return u[0] - v[0];
                }
            }
        );
        pq.offer(new int[]{0, src, 0});
        while (!pq.isEmpty()){
            int[] curr = pq.poll();
            int curdist = curr[0];
            int curnode = curr[1];
            int cursteps = curr[2];
            if (cursteps >= stops[curnode] || cursteps > k + 1)
                continue;
            stops[curnode] = cursteps;
            if (dst == curnode) 
                return curdist;
            if (!graph.containsKey(curnode))
                continue;
            for(int[] adj: graph.get(curnode)){
                pq.offer(new int[]{curdist + adj[1], adj[0], cursteps + 1});
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna