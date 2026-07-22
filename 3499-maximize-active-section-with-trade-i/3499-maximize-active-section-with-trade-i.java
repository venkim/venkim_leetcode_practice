class Solution {
    private static final char ZERO = '0';
    private static final char ONEX = '1';
    public int maxActiveSectionsAfterTrade(String s) {
        int prezero = 0, curzero = 0, n = s.length();
        int cntones = 0, maxzero = 0, idx = 0;
        while (idx < n){
            while (idx < n && s.charAt(idx) == ONEX){
                idx += 1;
                cntones += 1;
            }
            while (idx < n && s.charAt(idx) == ZERO){
                idx += 1;
                prezero += 1;
            }
            while (idx < n){
                while (idx < n && s.charAt(idx) == ONEX){
                    idx += 1;
                    cntones += 1;
                }
                if (idx == n)
                    break;
                while (idx < n && s.charAt(idx) == ZERO){
                    idx += 1;
                    curzero += 1;
                }
                maxzero = Math.max(maxzero, curzero + prezero);
                prezero = curzero;
                curzero = 0;
            }
        }
        return maxzero + cntones;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna