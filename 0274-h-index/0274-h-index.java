class Solution {
    public int hIndex(int[] cits) {
        int n = cits.length;
        int[] bucket = new int[1+n];
        for(int i = 0; i < n; i++){
            int idx = Math.min(n, cits[i]);
            bucket[idx] += 1;
        }

        int h = n, sum = 0;
        for(h = n; sum <= h; h -= 1){
            sum += bucket[h];
        }
        return h + 1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna