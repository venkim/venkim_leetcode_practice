class Logger {
    Map<String,Integer> nlogmap;
    Map<String,Integer> ologmap;
    int oldtimestamp;
    public Logger() {
        nlogmap = new HashMap<>();
        ologmap = new HashMap<>();
        this.oldtimestamp = -1000;
    }
    
    public boolean shouldPrintMessage(int timestamp, String message) {
        if (oldtimestamp + 10 < timestamp){
            // rotation if needed.
            ologmap = nlogmap;
            nlogmap = new HashMap<>();
        }
        // both new and old does not contain
        if (!nlogmap.containsKey(message) &&
            !ologmap.containsKey(message)){
            oldtimestamp = timestamp;
            nlogmap.put(message, timestamp);
            return true;
        }
        // one of them has it - if old contains
        if (!nlogmap.containsKey(message)){
            int prev = ologmap.get(message);
            if (prev + 10 <= timestamp){
                nlogmap.put(message,timestamp);
                oldtimestamp = timestamp;
                return true;
            } else {
                return false;
            }
        }
        // if new has it
        if (nlogmap.containsKey(message)){
            int prev = nlogmap.get(message);
            if (prev + 10 <= timestamp){
                nlogmap.put(message, timestamp);
                oldtimestamp = timestamp;
                return true;
            } else {
                return false;
            }
        }
        return false;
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