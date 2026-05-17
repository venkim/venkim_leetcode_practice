class Solution {
    public int hammingDistance(int x, int y) {
        int mask = 1, rslt = 0;
        
        while (x !=0 || y != 0){
            int xbit = 0, ybit = 0;
            if (x != 0){
                xbit = x & 1;
            }
            if (y != 0){
                ybit = y & 1;
            }
            if (xbit != ybit){
                rslt += 1;
            }
            x = x >> 1;
            y = y >> 1;
        }
        return rslt;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna