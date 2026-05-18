class Solution {
    public int firstMissingPositive(int[] nums) {
        int[] a = nums;
        int n = a.length, i = 0;
        while (i < n){
            int elem = a[i];
            if (elem <= 0 || elem > n){
                i += 1;
                continue;
            }
            int corr_idx = elem - 1;
            if (a[corr_idx] != elem){
                swap(a, corr_idx, i);
            } else {
                i += 1;
            }
        }

        i = 0;
        for( i = 0; i < n; i++){
            if (a[i] != i+1){
                return i+1;
            }
        }
        return (1+n);   
    }
    private void swap(int[] a, int u, int v){
        int t = a[u];
        a[u] = a[v];
        a[v] = t;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna