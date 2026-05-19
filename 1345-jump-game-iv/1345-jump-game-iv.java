class Solution {
    int n;
    public int minJumps(int[] arr) {
        this.n = arr.length;
        // set rslt to max value possible + 1
        int rslt = n;
        // value map to index
        Map<Integer,List<Integer>> valmap = new HashMap<>(); 
        for(int i = 0; i < n; i++){
            valmap.putIfAbsent(arr[i], new ArrayList<>());
            valmap.get(arr[i]).add( i ); 
        }
        boolean[] visited = new boolean[n];
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0,0});
        visited[0] = true;
        while (!q.isEmpty()){
            int[] curr = q.poll();
            if (curr[0] == n-1){
                return curr[1];
            }
            // get the possible jumps points
            List<Integer> lst = valmap.get(arr[curr[0]]);
            lst.add(curr[0]+1);
            lst.add(curr[0]-1);
   
            for(int idx: lst){
                if (isValid(idx) && !visited[idx]){
                    visited[idx] = true;
                    q.offer(new int[]{idx,1 + curr[1]});
            
                }
            }
            lst.clear();
        }
        return rslt;
    }
    private boolean isValid(int u){
        if (u < 0 || u >= n)
            return false;
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna