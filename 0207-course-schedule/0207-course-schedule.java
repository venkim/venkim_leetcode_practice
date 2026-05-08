class Solution {
    Map<Integer, List<Integer>> graph;
    int[] indeg;
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        indeg = new int[numCourses];
        graph = new HashMap<>();
        for(int[] prereq: prerequisites){
            int src = prereq[1];
            int dst = prereq[0];
            indeg[dst]++;
            graph.putIfAbsent(src, new ArrayList<>());
            graph.get(src).add(dst);
        }

        Queue<Integer> q = new ArrayDeque<>();
        // Add all courses that have no prereqs - they can be taken without 
        // any restriction
        for(int i = 0; i < numCourses; i++){
            if (indeg[i] == 0){
                q.offer(i);
            }
        }

        Stack<Integer> stk = new Stack<>();
        while (!q.isEmpty()){
            int curcrs = q.poll();
            stk.push(curcrs);
            // no dependencies - so continue
            if (!graph.containsKey(curcrs)){
                continue;
            }
            // now all the courses that depend on curcrs can be taken
            for(int depcrs: graph.get(curcrs)){
                indeg[depcrs]--;
                if (indeg[depcrs] == 0){
                    // add to q - to process this depcrs - to 
                    q.offer(depcrs);
                }
            }
        }

        if (stk.size() == numCourses)
            return true;
        return false;
    }
}