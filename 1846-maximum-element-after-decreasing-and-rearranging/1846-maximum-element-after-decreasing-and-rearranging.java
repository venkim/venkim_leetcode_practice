class Solution {
    public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
        Arrays.sort(arr);
        
        int rslt = 1, n = arr.length;
        arr[0] = 1;
        int idx = 1;
       
        while (idx < n){
            if (arr[idx] - rslt >= 1){
                rslt += 1;
            }
            idx += 1;
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna