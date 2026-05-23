class Solution {
    public int minJumps(int[] arr) {
        int n = arr.length;
        Map<Integer,List<Integer>> val2Idxlist = new HashMap<>();
        for(int i = 0; i < n; i++){
            val2Idxlist.putIfAbsent(arr[i], new ArrayList<>());
            val2Idxlist.get(arr[i]).add(i);
        }
        int minsteps = Integer.MAX_VALUE;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0,0});
        Set<Integer> seen = new HashSet<>();
        seen.add(0);
        while (!q.isEmpty()){
            int sz = q.size();
            while (sz-- > 0){
                int[] curr = q.poll();
                if (curr[0] == n-1){
                    return curr[1];
                }
                int idx = curr[0];
                int nsteps = curr[1];
                if (idx - 1 >= 0 && seen.add(idx-1)){
                    q.offer(new int[]{idx-1, nsteps + 1});
                }
                if (idx + 1 < n && seen.add(idx+1)){
                    q.offer(new int[]{idx+1, nsteps + 1});
                }
                if (val2Idxlist.containsKey(arr[idx])){
                    for(int neighidx: val2Idxlist.get(arr[idx])){
                        if (seen.add(neighidx)){
                            q.offer(new int[]{neighidx, 1 + nsteps});
                        }
                    }
                    val2Idxlist.get(arr[idx]).clear();
                }
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna