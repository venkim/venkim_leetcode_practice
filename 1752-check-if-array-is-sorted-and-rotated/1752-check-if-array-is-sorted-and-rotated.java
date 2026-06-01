class Solution {
    public boolean check(int[] a) {
        int n = a.length;
        boolean inversion = false;
        for(int i = 0; i < n; i++){
            if (a[i] > a[(i+1) % n]){
                if (inversion)
                    return false;
                inversion = true;
            }
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna