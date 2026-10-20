class Logger {
    Map<String, Deque<Integer>> logmap;
    public Logger() {
        logmap = new HashMap<>();
    }
    
    public boolean shouldPrintMessage(int timestamp, String message) {
        if (!logmap.containsKey(message)){
            logmap.put(message, new ArrayDeque<Integer>());
            logmap.get(message).offerLast(timestamp);
            return true;
        }

        Deque<Integer> dq = logmap.get(message);
        while (!dq.isEmpty() && dq.peekFirst() <= timestamp - 10){
            dq.pollFirst();
        }

        if (!dq.isEmpty()){
            return false;
        }

        logmap.get(message).offerLast(timestamp);
        return true;

    }
}

/**
 * Your Logger object will be instantiated and called as such:
 * Logger obj = new Logger();
 * boolean param_1 = obj.shouldPrintMessage(timestamp,message);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna