class Solution {
    private static final char LFT = '(';
    private static final char RGT = ')';
    public int maxDepth(String s) {
        int dep = 0, maxdep = 0;
        for(int i = 0; i < s.length(); i++){
            char chq = s.charAt(i);
            if (chq == LFT){
                dep++;
            } else if (chq == RGT){
                dep--;
            }
            maxdep = Math.max(maxdep, dep);
        }
        return maxdep;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna