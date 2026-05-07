class Solution {
    Map<Integer, List<Integer>> graph;
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        graph = new HashMap<>();
        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];
            graph.putIfAbsent(u, new ArrayList<>());
            graph.get(u).add(v);
            graph.putIfAbsent(v, new ArrayList<>());
            graph.get(v).add(u);
        }
        
        Queue<Integer> q = new LinkedList<>();
        Set<Integer> vis = new HashSet<>();
        q.offer(source);
        vis.add(source);
        while (!q.isEmpty()){
            int curr = q.poll();
            if (curr == destination) return true;
            for(Integer adjNode: graph.get(curr)){
                if (vis.add(adjNode))
                    q.offer(adjNode);
            }
        }
        return false;
    }
}