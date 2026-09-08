class Solution {
    public int[][] highFive(int[][] items) {
        Map<Integer, PriorityQueue<Integer>> scoremap;

        scoremap = new HashMap<>();
        for(int[] item: items){
            int id = item[0];
            int score = item[1];
            scoremap.putIfAbsent(id, new PriorityQueue<>());
            scoremap.get(id).add(score);
            if (scoremap.get(id).size() > 5)
                scoremap.get(id).poll();
        }

        int n = scoremap.size();
        int idx = 0;
        int[][] rslt = new int[n][2];
        for(Map.Entry<Integer, PriorityQueue<Integer>> ent: scoremap.entrySet()){
            int id = ent.getKey();
            PriorityQueue<Integer> pq = ent.getValue();
            int total = 0;
            while (!pq.isEmpty()){
                total += pq.poll();
            }
            rslt[idx][0] = id;
            rslt[idx][1] = total / 5;
            idx += 1;
        } 
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna