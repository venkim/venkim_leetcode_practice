class Solution {
    private static final char HASH = '#';
    private static final char STAR = '*';
    private static final char PCTX = '%';
    public String processStr(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < s.length(); i++){
            char chq = s.charAt(i);
            if (chq == HASH){
                sb.append(sb);
            } else if (chq == STAR){
                int idx = sb.length() - 1;
                if (idx >= 0)
                    sb.deleteCharAt(idx);
            } else if (chq == PCTX){
                sb.reverse();
            } else {
                sb.append(chq);
            }
        }
        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna