class Solution {
    private static final char HASH = '#';
    private static final char STAR = '*';
    private static final char PCTX = '%';
    public char processStr(String s, long k) {
        long len = 0;
        for(int i = 0; i < s.length(); i++){
            char chq = s.charAt(i);
            switch (chq){
                case STAR : if (len > 0)
                        len -= 1;
                        break;
                case HASH :
                        len *= 2;
                        break;
                case PCTX :
                        break;
                default :
                        len += 1;
                        break;
            }
        }
        if (k + 1 > len)
            return '.';
        for(int i = s.length() - 1; i >= 0;i--){
            char chq = s.charAt(i);
            switch (chq){
                case STAR :
                    len += 1;
                    break;
                case HASH :
                    if (k + 1 > (len + 1)/2){
                        k -= len/2;
                    }
                    len = (len + 1)/2;
                    break;
                case PCTX :
                    k = len - k - 1;
                    break;
                default :
                    if (k + 1 == len){
                        return chq;
                    }
                    len -= 1;
                    break;
            }
        }
        return '.';
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna