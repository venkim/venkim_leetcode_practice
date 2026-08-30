class Solution {
    public int minimumDeletions(int[] a) {
        int minidx = 0, maxidx = 0, n = a.length;
        for(int i = 0; i < n; i++){
            int cand = a[i];
            if (cand < a[minidx]){
                minidx = i;
            }
            if (cand > a[maxidx]){
                maxidx = i;
            }
        }

        int l = Math.min(minidx, maxidx);
        int r = Math.max(minidx, maxidx);

        return Math.min( Math.min(r+1, n-l) , l + 1 + n -r);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna