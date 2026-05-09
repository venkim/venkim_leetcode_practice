class Solution {

    public int minJumps(int[] nums) {
        int n = nums.length;
        int maxval = nums[0];
        for(int i = 0; i < n; i++){
            maxval = Math.max(maxval, nums[i]);
        }
        boolean[] primes = computePrimes(maxval);
        Map<Integer,List<Integer>> val2idx = new HashMap<>();
        for(int i = 0; i < n; i++){
            val2idx.putIfAbsent(nums[i], new ArrayList<>());
            val2idx.get(nums[i]).add(i);
        }

        Set<Integer> vis = new HashSet<>();
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0] = 0;
        
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(0); // Add starting idx to q

        while (!q.isEmpty()){
            int node = q.poll();
            if (node - 1 >= 0 && dist[node-1] == Integer.MAX_VALUE){
                q.offer(node - 1);
                dist[node - 1] = 1 + dist[node];
            }
            if (node + 1 < n && dist[node+1] == Integer.MAX_VALUE){
                q.offer(node + 1);
                dist[node + 1] = 1 + dist[node];
            }

            if (!primes[nums[node]] || vis.contains(nums[node])){
                continue;
            }
            int i = 1;
            while (true){
                long new_node_val = (long)(i * nums[node]);
                if (new_node_val > maxval) break;

                int new_node = (int)(new_node_val);
                if (val2idx.containsKey(new_node)){
                    for(int new_node_idx : val2idx.get(new_node)){
                        if (dist[new_node_idx] == Integer.MAX_VALUE){
                            q.offer(new_node_idx);
                            dist[new_node_idx] = 1 + dist[node];
                        }
                    }
                }
                i += 1;
            }
            vis.add(nums[node]);
            if (dist[n-1] != Integer.MAX_VALUE){
                break;
            }
        }
        return dist[n-1];
        
    }
    private boolean[] computePrimes(int u){
        boolean[] primes = new boolean[1+u];
        Arrays.fill(primes, true);
        primes[1] = false;
        for(int i = 2; i <= u; i++){
            if (!primes[i]) continue;
            if (primes[i]){
                if (i*i*1l > u) break;
                for(int j = i*i; j < 1 + u; j += i){
                    primes[j] = false;
                }
            }
        }
        return primes;
    }
}