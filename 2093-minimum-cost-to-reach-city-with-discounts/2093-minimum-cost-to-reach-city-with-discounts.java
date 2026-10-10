class Solution {
    // construct a graph
    //    discounts - are there -but limited number
    //  single source - djikstra sum  -- 0 to n-1 
    public int minimumCost(int n, int[][] highways, int discounts) {
        Map<Integer, List<int[]>> graph = new HashMap<>();
        for(int[] hi: highways){
            int frm = hi[0];
            int tox = hi[1];
            int cost = hi[2];
            graph.putIfAbsent(frm, new ArrayList<>());
            graph.get(frm).add(new int[]{tox, cost});
            graph.putIfAbsent(tox, new ArrayList<>());
            graph.get(tox).add(new int[]{frm, cost});
        }
        
        // now that we have a graph, how to do priority queue to
        // account for cost going from 0 to n-1
        // djikstra expolores the lowest ones first by using a Pq
        // decide what to store [cost, src,  tokensused]
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            new Comparator<int[]>(){
                public int compare(int[] u, int[] v){
                    return u[0] - v[0];
                }
            }
        );
        // need to have some sort of node and discount used
        int[][] dist = new int[n][1 + discounts];
        boolean[][] vis = new boolean[n][1 + discounts];

        for(int i = 0; i < n; i++){
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }
        dist[0][0] = 0; // signifiying that node 0 and disc 0 is ZERO
        // cost = 0, src = 0, discused = 0
        pq.offer(new int[]{0, 0, 0 });
        while (!pq.isEmpty()){
            int[] curr = pq.poll();
            int curcost = curr[0];
            int curnode = curr[1];
            int crdused = curr[2];
            if (vis[curnode][crdused])
                continue;
            vis[curnode][crdused] = true;
            if (!graph.containsKey(curnode)) continue;
            for(int[] neigh: graph.get(curnode)){
                int neighnode = neigh[0];
                int neightoll = neigh[1];

                if (curcost + neightoll < dist[neighnode][crdused]){
                    dist[neighnode][crdused] = curcost + neightoll;
                    pq.offer(new int[]{curcost + neightoll, neighnode, crdused});
                }

                // if discount remains - we can try to use
                if (crdused < discounts){
                    int costwithdisc = curcost + neightoll/2;
                    if (costwithdisc < dist[neighnode][1 + crdused]){
                        dist[neighnode][1+crdused] = costwithdisc;
                        pq.offer(new int[]{costwithdisc, neighnode, 1 + crdused});
                    }
                }
            }
        }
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