class Solution {
    public int minimumSwaps(int[] a) {
        int n = a.length;
        int lft = 0, rgt = n-1, rslt = 0;
        while (lft <= rgt){
            // position rgt to a nonzero
            if (a[rgt] == 0){
                rgt -= 1;
                continue;
            }
            // if a[lft] is zero, swap and incr count
            if (a[lft] == 0){
                swap(a,lft, rgt);
                rslt += 1;
                rgt -= 1;
            }
            lft += 1;
        }
        return rslt;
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