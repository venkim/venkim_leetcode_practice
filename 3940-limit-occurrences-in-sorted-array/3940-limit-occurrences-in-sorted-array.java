class Solution {
    public int[] limitOccurrences(int[] a, int k) {
        int prev = -1, n = a.length, curcount = 0;
        int slow = 0, fast = 0;
        while (fast < n){
            if (fast == 0 || a[fast] != a[fast - 1]){
                a[slow++] = a[fast];
                curcount = 1;
            } else if (curcount < k){
                a[slow++] = a[fast];
                curcount += 1;
            }
            fast += 1;
        }
        
        return Arrays.copyOfRange(a, 0, slow);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna