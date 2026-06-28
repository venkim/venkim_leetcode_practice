class Solution {
    public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
        Arrays.sort(arr);

        int idx = 0, n = arr.length;
        if (arr[idx] != 1){
            arr[idx] = 1;
        }
        int rslt = 1;
        idx = 1;
        while (idx < n){
            if (arr[idx] - rslt >= 1){
                rslt++;
            }
            idx++;
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna