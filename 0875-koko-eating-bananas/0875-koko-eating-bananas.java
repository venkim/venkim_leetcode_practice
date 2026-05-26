class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int lo = 1, hi = 1;
        for(int pile: piles){
            hi = Math.max(hi, pile);
        }
        int rslt = hi;
        while (lo <= hi){
            int midrate = lo + (hi - lo)/2;
            if (canFinish(midrate, piles, h)){
                hi = midrate - 1;
                rslt = midrate;
            } else {
                lo = midrate + 1;
            }
        }
        return rslt;
    }
    private boolean canFinish(int urate, int[] piles, int hours){
        long curhours = 0;
        for(int i = 0; i < piles.length; i++){
            curhours += (1l*piles[i] / urate);
            if (piles[i] % urate != 0){
                curhours += 1;
            }
        }
        if (curhours <= 1l*hours) return true;
        return false;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna