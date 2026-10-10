class Solution {
    public int minimumCost(int n, int[][] highways, int discounts) {
       Map<Integer, List<int[]>> graph = new HashMap<>();
        for(int i = 0; i < n; i++){
            graph.put(i, new ArrayList<int[]>());
        }    
        for(int[] highway: highways){
            int u = highway[0];
            int v = highway[1];
            int toll = highway[2];
            graph.get(u).add( new int[]{v, toll} );
            graph.get(v).add( new int[]{u, toll} );
        }

        // Min-heap pq - to store [cost, city, discountsused]
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            new Comparator<int[]>(){
                public int compare(int[] u, int[] v){
                    return u[0] - v[0];
                }
            }
        );
        // start with cost 0 from city 0 with useddisc = 0 
        pq.offer(new int[]{0,0,0});
        
        int[][] dist = new int[n][1 + discounts];
        // dijisktra dist - cost to reach node u with discused 
        for(int[] row: dist){
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        // only for reaching city 0, with disc 0 is cost ZERO.
        dist[0][0] = 0;

        // early term - once city is explored
        boolean[][] visited = new boolean[n][1+discounts];
        while (!pq.isEmpty()){
            int[] curr = pq.poll();
            int curcost = curr[0];
            int curcity = curr[1];
            int curduse = curr[2];

            if (visited[curcity][curduse]){
                continue; // already explored
            }
            visited[curcity][curduse] = true;

            for(int[] neigh: graph.get(curcity)){
                int neighcity = neigh[0];
                int neightoll = neigh[1];

                // dont use disc
                if (curcost + neightoll < dist[neighcity][curduse]){
                    dist[neighcity][curduse] = dist[curcity][curduse] + neightoll;
                    pq.offer(new int[]{dist[neighcity][curduse], neighcity, curduse });
                }

                // use disct only if available
                if (curduse < discounts){
                    int costwithdisc = curcost + neightoll/2;
                    if (costwithdisc < dist[neighcity][1 + curduse]){
                        dist[neighcity][1+curduse] = costwithdisc;
                        pq.offer(new int[]{costwithdisc, neighcity, curduse + 1});
                    } 
                }
            }
        }
        
        // find min cost to reach city n-1 with any num of disc
        int mincost = Integer.MAX_VALUE;
        for(int d = 0; d <= discounts; d++){
            mincost = Math.min(mincost, dist[n-1][d]);
        }
        if (mincost == Integer.MAX_VALUE) return -1;
        return mincost;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna