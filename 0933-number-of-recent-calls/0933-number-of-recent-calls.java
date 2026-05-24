class RecentCounter {
    Deque<Integer> dq;

    public RecentCounter() {
        dq = new ArrayDeque<>();
    }
    
    public int ping(int t) {
        int threshold = Math.max(0, t - 3000);
        dq.offerLast(t);
        while (!dq.isEmpty() && dq.peekFirst() < threshold){
            dq.pollFirst();
        }
        return dq.size();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna