class Logger {
    Map<String, List<Integer>> logmap;
    
    public Logger() {
        logmap = new HashMap<>();
    }
    
    public boolean shouldPrintMessage(int timestamp, String message) {
        if (!logmap.containsKey(message)){
            logmap.put(message, new ArrayList<>());
            logmap.get(message).add(timestamp);
            return true;
        }    
        List<Integer> lst = logmap.get(message);
        int lsttime = lst.get(lst.size() - 1);
        boolean retval = false;
        if (timestamp >= lsttime + 10){
            retval = true;
            lst.add(timestamp);
        } 
        return retval;

    }
}

/**
 * Your Logger object will be instantiated and called as such:
 * Logger obj = new Logger();
 * boolean param_1 = obj.shouldPrintMessage(timestamp,message);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna