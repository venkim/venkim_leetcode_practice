class Solution {
    int low, high;
    public List<Integer> sequentialDigits(int low, int high) {
        this.low = low;
        this.high = high;
        int minlen = getLength(low);
        int maxlen = getLength(high);
        List<Integer> lst = new ArrayList<>();
        for(int ln = minlen; ln <= maxlen; ln += 1){
            populateList(ln, lst);
        }
        return lst;
    }
    private void populateList(int len, List<Integer> lst){
        for(int sta = 1; sta <= 10 - len; sta += 1){
            int val = sta;
            int curr = sta;
            for(int j = 1; j < len; j += 1){
                curr += 1;
                val = val*10 + curr;
            }
            if (val >= low && val <= high)
                lst.add( val );
        }
    }
    private int getLength(int u){
        int len = 0;
        while (u > 0){
            len += 1;
            u /= 10;
        }
        return len;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna