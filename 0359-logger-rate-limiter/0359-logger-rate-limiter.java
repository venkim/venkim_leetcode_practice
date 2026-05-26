class Logger {
   
    Map<String,Integer> nlogmap;
    public Logger() {
        nlogmap = new HashMap<>();
    }
    
    public boolean shouldPrintMessage(int timestamp, String message) {
        if (!nlogmap.containsKey(message)){
            nlogmap.put(message, timestamp);
            return true;
        }
        int prev = nlogmap.get(message);
        if (timestamp - prev >= 10){
            nlogmap.put(message, timestamp);
            return true;
        } else {
            return false;
        }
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