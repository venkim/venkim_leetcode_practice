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