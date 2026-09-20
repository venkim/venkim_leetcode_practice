class Solution {
    public long shadowPairs(int[] nums) {
        long rslt = 0;
        Deque<Integer> dq = new LinkedList<>();
        Map<Integer,Integer> frqmap = new HashMap<>();
        for(int x: nums){
            while (!dq.isEmpty() && dq.peekLast() > x){
                int top = dq.pollLast();
                frqmap.put(top, frqmap.get(top) - 1);
            }

            rslt += dq.size() - frqmap.getOrDefault(x, 0);
            dq.offerLast(x);
            frqmap.put(x, frqmap.getOrDefault(x, 0) + 1);
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna