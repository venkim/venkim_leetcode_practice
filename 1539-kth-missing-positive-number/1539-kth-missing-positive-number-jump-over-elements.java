class Solution {
    public int findKthPositive(int[] arr, int k) {
        int n = arr.length, rgt = 0;
        if (n == 1){
            if (k < arr[0]){
                return k;
            } else {
                return k + 1;
            }
        }
        for(rgt = 0; rgt < n; rgt++){
            int diff = 0;
            if (rgt != 0){
                diff = arr[rgt] - arr[rgt - 1] - 1;
            } else {
                diff = arr[rgt] - 1;
            }
            System.out.println("rgt is " + rgt + " diff = " + diff);
            if (k <= diff){
                if (rgt > 0){
                    return arr[rgt - 1] + k;
                } else {
                    return k;
                }
            } else {
                k -= diff;
            }
        }
        return arr[n-1] + k;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna