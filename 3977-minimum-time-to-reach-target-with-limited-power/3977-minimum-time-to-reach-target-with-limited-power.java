class Solution {
    Map<Integer, List<int[]>> graph = new HashMap<>();
    public long[] minTimeMaxPower(int n, int[][] edges, int power, int[] cost, int source, int target) {
        for(int i = 0; i < n; i++){
            graph.put(i, new ArrayList<>());
        }
        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];
            int t = edge[2];

            graph.get(u).add(new int[]{v, t});
        }

        // djikstra -- dp with [node][ power ] ----> time taken
        long[][] dp = new long[n][1 + power];
        for(int i = 0; i < n; i++){
            Arrays.fill(dp[i], Long.MAX_VALUE);
        }
        // at source any power - particularly power - time taken is 0
        dp[source][power] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>(
            new Comparator<long[]>(){
                public int compare(long[] u, long[] v){
                    if (u[2] != v[2]){
                        return Long.compare(u[2] , v[2]); // priority of lowest time
                    } else {
                        return Long.compare(v[1] , u[1]); // if same power, 
                    }
                }
            }
        );
        pq.offer(new long[]{source, power, 0});
        while (!pq.isEmpty()){
            long[] curr = pq.poll();
            int curnode = (int)(curr[0]);
            int curpwr = (int)curr[1];
            long curtime = curr[2];

            if (curnode == target){
                return new long[]{curtime, curr[1]};
            }

            if (dp[curnode][curpwr] < curtime)
                continue;
            
            // cannot move to next -- due to lack of power
            if (curpwr < cost[curnode])
                continue;
            int newpwr = curpwr - cost[curnode];
            
            for(int[] adjnodetime: graph.get(curnode)){
                int adjnode = adjnodetime[0];
                long adjtime = curtime + adjnodetime[1];

                if (dp[adjnode][newpwr] <= adjtime)
                    continue;
                pq.offer(new long[]{(long)adjnode, newpwr, adjtime});
                dp[adjnode][newpwr] = adjtime;
            }
        }
        return new long[]{-1, -1};
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna