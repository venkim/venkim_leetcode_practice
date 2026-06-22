class Solution {
    public int countValidSubarrays(int[] a, int x) {
        int n = a.length;
        long[] cumsum = new long[n];
        cumsum[0] = a[0];
        for(int i = 1; i < n; i++){
            cumsum[i] = cumsum[i-1] + a[i];
        }

        int rslt = 0;
        for(int rgt = 0; rgt < n; rgt += 1){
            for(int lft = 0; lft <= rgt; lft += 1){
                long psum = cumsum[rgt];
                if (lft > 0){
                    psum -= cumsum[lft - 1];
                }
                String s = String.valueOf(psum);
                // System.out.println("s is " + s + " lft = " + lft + " rgt = " + rgt);
                int len = s.length();
                if (s.charAt(0) == (x + '0') && s.charAt(len-1) == (x + '0')){
                    rslt += 1;
                }
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna