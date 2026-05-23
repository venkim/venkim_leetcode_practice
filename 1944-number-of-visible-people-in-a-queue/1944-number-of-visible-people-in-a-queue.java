class Solution {
    public int[] canSeePersonsCount(int[] heights) {
        int n = heights.length;
        int[] rslt = new int[n];
        Deque<Integer> dq = new ArrayDeque<>();
        for(int i = 0; i < n; i++){
            int elem = heights[i];
            while (!dq.isEmpty() && heights[dq.peekLast()] < elem){
                int shortie = dq.pollLast();
                rslt[shortie] += 1;
            }
            if (!dq.isEmpty()){
                // this guy is taller and so he can see
                // more shorties earlier may have incremented this count
                rslt[dq.peekLast()] += 1;
            }
            dq.offerLast(i);
        }

        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna