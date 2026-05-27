class Solution {
    public int thirdMax(int[] a) {
        long max1 = Long.MIN_VALUE;
        long max2 = max1, max3 = max1;
        int n = a.length;
        for(int i = 0;i < n; i++){
            int elem = a[i];
            if (elem == max1 || elem == max2 || elem == max3){
                continue;
            }

            if (max1 < elem){
                max3 = max2;
                max2 = max1;
                max1 = elem;
            } else if (max2 < elem){
                max3 = max2;
                max2 = elem;
            } else if (max3 < elem){
                max3 = elem;
            }
        }
        if (max3 == Long.MIN_VALUE){
            return (int)max1;
        }
        return (int)max3;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna