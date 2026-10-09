class Solution {
    private static final char LFTB = '(';
    private static final char RGTB = ')';
    public int minInsertions(String s) {
        int lftNeeded = 0, rgtNeeded = 0, n = s.length();
        for(int i = 0; i < n; i++){
            char chq = s.charAt(i);
            if (chq == LFTB){
                if (rgtNeeded % 2 == 1){
                    rgtNeeded -= 1;
                    lftNeeded += 1;
                }
                rgtNeeded += 2;
            } else {
                rgtNeeded -= 1;
                if (rgtNeeded < 0){
                    lftNeeded += 1;
                    rgtNeeded += 2;
                }
            }
        }
        return lftNeeded + rgtNeeded;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna