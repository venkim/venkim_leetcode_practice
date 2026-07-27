class Solution {
    public int maxProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int max1idx = -1, max2idx = -1;
        for(int i = 0; i < nums.length; i++){
            int x = nums[i];
            if (x > max1){
                // replace 
                max2 = max1;
                max2idx = max1idx;
                max1 = x;
                max1idx = i;
                System.out.println("max1 = " + max1 + " max2 = " + max2);
            } else if (x > max2){
                max2 = x;
                max2idx = i;
            }
        }
        return (max1 - 1)*(max2 - 1);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna