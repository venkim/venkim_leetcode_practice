class Solution {
    public boolean check(int[] a) {
        int n = a.length;
        int invcount = 0;
        // are there any inversions
        for(int i = 1; i < n; i++){
            if (a[i-1] > a[i]){
                invcount += 1;
            }
        }
        // already sorted
        if (invcount == 0 && a[0] < a[n-1]) return true;
        // too many inversions - cannot have been sorted.
        if (invcount > 1) return false;
        // could be sorted - but with one inversion and first < last - not a valid sorted array
        if (invcount == 1 && a[0] < a[n-1]) return false;
        return true;        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna