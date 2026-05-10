class Solution {
    
    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        List<Integer> rslt = new ArrayList<>();
        if (n <= 2){
            for(int i = 0; i < n; i++){
                rslt.add(i);
            }
            return rslt;
        }
        
        int[] indeg = new int[n];
        Map<Integer,List<Integer>> graph = new HashMap<>();
        for(int i = 0; i < edges.length; i++){
            int src = edges[i][0];
            int dst = edges[i][1];
            indeg[src] += 1;
            indeg[dst] += 1;
            graph.putIfAbsent(src, new ArrayList<>());
            graph.putIfAbsent(dst, new ArrayList<>());
            graph.get(src).add(dst);
            graph.get(dst).add(src);
        }

        // start from leaf nodes and add to topological sort
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < n; i++){
            if (indeg[i] == 1){
                q.offer(i);
            }
        }
        int numleaves = n;

        while (numleaves > 2){
            int sz = q.size();
            // we are going to remove all these leaf nodes
            numleaves -= sz;
            Queue<Integer> newLeaves = new LinkedList<>();
            while (!q.isEmpty()){
                int curr = q.poll();
                for(int adjNode: graph.get(curr)){
                    indeg[adjNode] -= 1;
                    // remove the leaf node from the graph
                    graph.get(adjNode).remove((Integer)(curr));
                    if (indeg[adjNode] == 1){
                        newLeaves.offer(adjNode);
                    }
                }
            }
            q = newLeaves;
        }        

        while (!q.isEmpty()){
            rslt.add(q.poll());
        }
        return rslt;
    }
}