class Solution {
    public long shadowPairs(int[] nums) {
        Deque<Integer> dq = new LinkedList<>();
        Map<Integer,Integer> frqmap = new HashMap<>();
        long rslt = 0, n = nums.length;
        for(int i = 0; i < n; i++){
            int x = nums[i];
            while (!dq.isEmpty() && nums[ dq.peekLast() ] > x){
                int top = nums[ dq.pollLast() ];
                frqmap.put(top, frqmap.get(top) - 1);
            }
            rslt += dq.size() - frqmap.getOrDefault(x, 0);
            dq.add( i );
            frqmap.put(x, 1 + frqmap.getOrDefault(x, 0));
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna