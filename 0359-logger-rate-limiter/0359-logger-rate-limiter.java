class Logger {
    Map<String,Integer> nlogmap;
    Map<String,Integer> ologmap;
    int oldtimestamp;
    public Logger() {
        nlogmap = new HashMap<>();
        ologmap = new HashMap<>();
        this.oldtimestamp = - 1000;
    }
    
    public boolean shouldPrintMessage(int timestamp, String message) {
        if (oldtimestamp + 10 <= timestamp){
            ologmap = nlogmap;
            nlogmap = new HashMap<>();
            oldtimestamp = timestamp;
        }
        if (nlogmap.containsKey(message)){
            return false;
        }
        if (ologmap.containsKey(message)){
            if (timestamp - ologmap.get(message) < 10){
                return false;
            }
        }
        nlogmap.put(message, timestamp);
        // oldtimestamp = timestamp;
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