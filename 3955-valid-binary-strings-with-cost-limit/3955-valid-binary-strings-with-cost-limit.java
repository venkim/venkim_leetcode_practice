class Solution {
    public List<String> generateValidStrings(int n, int k) {
        int max = (1 << n);
        List<String> rslt = new ArrayList<>();
        for(int x = 0; x < max; x++){
            if (isValid(x, k, n)){
                String bx = Integer.toBinaryString(x);
                if (bx.length() > n) {
                    bx = bx.substring(bx.length() - n);
                }
                bx = "0".repeat(n - bx.length()) + bx;
                rslt.add(bx);
            }
        }
        return rslt;
    }
    private boolean isValid(int elem, int k, int n){
        int x = elem;
        int cost = 0;
        int prev = -1;
        int idx = 0;
        while (x > 0){
            int rem = x % 2;
            int ridx = n - 1 - idx;
            idx += 1;
            if (rem == 1){
                cost += ridx;
            }
            if (rem == prev && rem == 1){
                return false;
            }
            prev = rem;
            x >>= 1;
        }
        if (cost > k) return false;
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna