class Solution {
    private static final char QUESTION = '?';
    public boolean sumGame(String num) {
        double res = 0;
        int n = num.length();
        for(int i = 0; i < n; i++){
            double sign;
            if (i < n/2){
                sign = 1;
            } else {
                sign = -1;
            }
            double value;
            if (num.charAt(i) == QUESTION){
                value = 4.5;
            } else {
                value = num.charAt(i) - '0';
            }
            res += sign * value;
        }
        if (Double.compare(res, 0.0) != 0){
            return true;
        } else {
            return false;
        }
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna