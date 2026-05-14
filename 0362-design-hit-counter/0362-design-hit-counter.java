class HitCounter {
    int[] timeary = new int[300];
    int[] count = new int[300];
    public HitCounter() {
        
    }
    
    public void hit(int timestamp) {
        int idx = timestamp % 300;
        if (timeary[idx] == timestamp){
            count[idx] += 1;
        } else {
            timeary[idx] = timestamp;
            count[idx] = 1;
        }
    }
    
    public int getHits(int timestamp) {
        move(timestamp);
        int rslt = 0;
        for(int i = 0;i < 300; i++){
            rslt += count[i];
        }
        return rslt;
    }
    private void move(int t){
        for(int i = t; i > Math.max(t - 300, 0); i--){
            int idx = i % 300;
            if (timeary[idx] != i){
                count[idx] = 0;
            }
        }

    }
}

/**
 * Your HitCounter object will be instantiated and called as such:
 * HitCounter obj = new HitCounter();
 * obj.hit(timestamp);
 * int param_2 = obj.getHits(timestamp);
 */

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna