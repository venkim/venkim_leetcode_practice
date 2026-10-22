class Solution {
    public int minOperations(int[] a) {
        int n = a.length;
        if (n == 1) return 0;
        int asc = 1, dsc = 1;
        for(int i = 1; i < n; i++){
            if (a[i] == (a[i-1] + 1) % n){
                asc += 1;
            }
            if (a[i-1] == (a[i] + 1)% n){
                dsc += 1;
            }
            if (asc == n && a[0] == 0){
                return 0;
            }
            if (asc == n){
                return Math.min(n - a[0], a[0] + 2);
            }
            if (dsc == n){
                return Math.min( n - a[n-1], a[n-1]) + 1;
            }
        }
        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna