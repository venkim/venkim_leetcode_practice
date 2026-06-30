class Solution {
    public int numberOfSubstrings(String s) {
        int n = s.length(), rslt = 0;
        int[] pos = new int[3];
        Arrays.fill(pos, -1);
        for(int i = 0; i < s.length(); i++){
            char chq = s.charAt(i);
            pos[chq -'a'] = i;
            rslt +=  (1 + Math.min(pos[0], Math.min(pos[1], pos[2])) );
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna