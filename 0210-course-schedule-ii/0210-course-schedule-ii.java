class Solution {
    public int[] findOrder(int numCourses, int[][] prereqs) {
        Map<Integer,List<Integer>> graph = new HashMap<>();
        int[] indeg = new int[numCourses];
        for(int[] pre: prereqs){
            int src = pre[1];
            int dst = pre[0];
            graph.putIfAbsent(src, new ArrayList<>());
            graph.get(src).add(dst);
            indeg[dst] += 1;
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < numCourses; i++){
            // courses that are origin only - i.e., not dependent on anything
            if (indeg[i] == 0){
                q.offer(i);
            }
        }
        // to keep the tasks in order
        Stack<Integer> stk = new Stack<>();

        while (!q.isEmpty()){
            int curcourse = q.poll();
            stk.push(curcourse);

            if (!graph.containsKey(curcourse))
                continue;
            for(int adjCourse: graph.get(curcourse)){
                indeg[adjCourse] -= 1;
                // all its depdencies are resolved
                if (indeg[adjCourse] == 0){
                    q.offer(adjCourse);
                }
            }
        }
        if (stk.size() == numCourses){
            int[] rslt = new int[numCourses];
            for(int i = numCourses -1; i >= 0; i--){
                rslt[i] = stk.pop();
            }
            return rslt;
        } 
        return new int[0];
    }
}