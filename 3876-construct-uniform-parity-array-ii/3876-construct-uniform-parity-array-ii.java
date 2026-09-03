class Solution {
    public boolean uniformArray(int[] nums) {
        int oddCount = 0, evenCount = 0;
        int minElement = nums[0];
        for(int x: nums){
            if (x % 2 == 0)
                evenCount += 1;
            else
                oddCount += 1;
            minElement = Math.min(minElement, x);
        }
        boolean isOddPossible = false, isEvenPossible = false;
        boolean isMinOdd = (minElement % 2 == 1);
        
        int n = nums.length;
        // need to find a minimum element of each element
        // so if minelement is even -- all elements have to be even
        // and if minelement is odd -- all other elements has to be even
        isOddPossible = isMinOdd;
        isEvenPossible = (oddCount == 0);
        return isOddPossible || isEvenPossible;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna