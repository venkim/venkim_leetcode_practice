class Solution {
    int n;
    public int minJumps(int[] arr) {
        Map<Integer,List<Integer>> valmap = new HashMap<>();
        this.n = arr.length;
        for(int i = 0; i < n; i++){
            int elem = arr[i];
            valmap.putIfAbsent(elem, new ArrayList<>());
            valmap.get(elem).add(i);
        }

        Set<Integer> seen = new HashSet<>();
        Set<Integer> seenValues = new HashSet<>();
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{0, 0});
        while (!q.isEmpty()){
            int[] curr = q.poll();
            int idx = curr[0];
            int numjumps = curr[1];
            if (idx == n-1){
                return numjumps;
            }

            if (isValid(idx - 1) && seen.add(idx - 1)){
                q.offer(new int[]{idx-1, numjumps + 1});
            }
            if (isValid(idx + 1) && seen.add(idx + 1)){
                q.offer(new int[]{idx+1, numjumps + 1});
            }
            if (!valmap.containsKey( arr[idx] )){
                continue;
            }
            // already processed once.
            if (seenValues.contains( arr[idx] )){
                continue;
            }
            for(int neigh: valmap.get( arr[idx] )){
                if (seen.add(neigh) ){
                    q.offer( new int[]{neigh, numjumps + 1});
                }
            }
            seenValues.add( arr[idx] );
        }
        return -1;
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