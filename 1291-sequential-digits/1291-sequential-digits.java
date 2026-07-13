class Solution {
    int lo, hi;
    int minlen, maxlen;
    public List<Integer> sequentialDigits(int low, int high) {
        this.lo = low;
        this.hi = high;
        this.minlen = getLen(lo);
        this.maxlen = getLen(hi);
        List<Integer> rslt = new ArrayList<>();
        for(int len = minlen;len <= maxlen; len++){
            populateList(rslt, len);
        }
        return rslt;
    }
    private void populateList(List<Integer> rslt, int len){
        for(int i = 1; i <= 9 - len + 1; i++){
            int sta = i;
            int val = sta;
            for(int j = 1; j < len; j++){
                int dig = (sta + j);
                val = val * 10 + dig;
            }
            if (val >= lo && val <= hi){
                rslt.add(val);
            }
        }
    }
    private int getLen(int u){
        int len = 0;
        while (u > 0){
            len += 1;
            u = u/10;
        }
        return len;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna