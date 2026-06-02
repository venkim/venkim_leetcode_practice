class Solution {
    public int[] dailyTemperatures(int[] temps) {
        int n = temps.length;
        int[] waitday = new int[n];
        Deque<Integer> dq = new ArrayDeque<>();
        for(int i = 0; i < n; i++){
            while (!dq.isEmpty() && temps[dq.peekLast()] < temps[i]){
                int prevday = dq.pollLast();
                waitday[prevday] = i - prevday; 
            }
            dq.offerLast(i);
        }
        return waitday;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna