class Solution {
    public boolean check(int[] a) {
        int n = a.length;
        int invcount = 0;
        for(int i = 1; i < n ; i++){
            if (a[i-1] > a[i]){
                invcount += 1;
            }
        }
        if (a[0] < a[n-1] && invcount == 0){
            return true;
        }
        if (invcount > 1)
            return false;
        else if (invcount == 1){
            if (a[0] < a[n-1]){
                return false;
            }
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna