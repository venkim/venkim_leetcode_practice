class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> frqmap = new HashMap<>();
        for(int x: nums){
            frqmap.put(x, 1 + frqmap.getOrDefault(x, 0));
        }

        // creates a PQ out of the map's ordering without touching either the array of the map
        // create a min PQ - so that you only keep k elements.
        PriorityQueue<Integer> pq = new PriorityQueue<Integer>(
            new Comparator<Integer>(){
                public int compare(Integer u, Integer v){
                    return frqmap.get(u).intValue() - frqmap.get(v).intValue();
                }
            }
        );
        // now populate the pq with frq map
        for(Map.Entry<Integer,Integer> ent: frqmap.entrySet()){
            pq.offer(ent.getKey());
            if (pq.size() > k) pq.poll();
        }

        int[] rslt = new int[k];
        for(int i = 0; i < k; i++){
            rslt[i] = pq.poll();
        }

        return rslt;
    }
}