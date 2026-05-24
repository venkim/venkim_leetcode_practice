class Logger {
    Map<String, Integer> oldlogmap;
    Map<String, Integer> newlogmap;
    int oldtimestamp;
    public Logger() {
        oldlogmap = new HashMap<>();
        newlogmap = new HashMap<>();
        oldtimestamp = -1000;
    }
    
    public boolean shouldPrintMessage(int timestamp, String message) {
        if (timestamp - oldtimestamp >= 10){
            oldlogmap = newlogmap;
            newlogmap = new HashMap<>();
            oldtimestamp = timestamp;
        }
        if (newlogmap.containsKey(message)){
            return false;
        }

        if (oldlogmap.containsKey(message)){
           int omtime = oldlogmap.get(message);
           if (timestamp - omtime < 10){
                return false;
           }
        }
        newlogmap.put(message, timestamp);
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
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna