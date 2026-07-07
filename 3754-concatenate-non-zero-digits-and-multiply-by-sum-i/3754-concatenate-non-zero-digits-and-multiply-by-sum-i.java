class Solution {
    public long sumAndMultiply(int n) {
        List<Integer> diglist = getDigits(n);
        int sum = 0; 
        long val = 0;
        for(int i = 0; i < diglist.size(); i++){
            sum = sum + diglist.get(i);
            val = val*10 + diglist.get(i);
        } 
        return val * sum;
    }
    List<Integer> getDigits(int u){
        List<Integer> res = new ArrayList<>();
        while (u > 0){
            int rem = u % 10;
            if (rem != 0)
                res.add(0, rem);
            u = u/10;
        }
        return res;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna