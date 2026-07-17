class Solution {
    int low,high;
    public List<Integer> sequentialDigits(int low, int high) {
        this.low = low;
        this.high = high;
        int minlen = getLength(low);
        int maxlen = getLength(high);

        List<Integer> rslt = new ArrayList<>();
        for(int len = minlen; len <= maxlen; len += 1){
            populateList(len, rslt);
        }
        return rslt;
    }
    private void populateList(int u, List<Integer> rslt){
        for(int sta = 1; sta <= 10 - u; sta += 1){
            int val = sta;
            for(int j = 1; j < u && sta + j <= 9; j += 1){
                val = val * 10 + (sta + j);
            }
            if (val >= low && val <= high){
                rslt.add(val);
            }
        }
    }
    private int getLength(int u){
        int rslt = 0;
        while (u > 0){
            rslt += 1;
            u /= 10;
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna