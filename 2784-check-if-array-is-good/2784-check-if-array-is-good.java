class Solution {
    public boolean isGood(int[] nums) {
        Arrays.sort(nums);
        for(int i = 0; i < nums.length - 1; i++){
            if (nums[i] != i+1){
                return false;
            }
        }
        //System.out.println("crossed first loop.");
        int n = nums.length;
        if (nums[n - 1] != n - 1){
            return false;
        }
        
        if (nums[n-1] != nums[n-2]){
            return false;
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna