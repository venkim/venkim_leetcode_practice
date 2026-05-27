class Solution {
    public String convert(String s, int numRows) {
        StringBuilder[] sbary = new StringBuilder[numRows];
        for(int i = 0; i < numRows; i++){
            sbary[i] = new StringBuilder();
        }
        int sz = s.length();
        int idx = 0;
        while (idx < sz){
            for(int i = 0; i < numRows && idx < sz; i++){
                sbary[i].append(s.charAt(idx++));
            }

            for(int i = numRows - 2; i > 0 && idx < sz; i--){
                sbary[i].append(s.charAt(idx++));
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < numRows; i++){
            sb.append(sbary[i]);
        }
        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna