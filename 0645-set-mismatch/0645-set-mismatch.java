class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        int[] rslt = new int[2];
        Set<Integer> seen = new HashSet<>();
        for(int x: nums){
            if (!seen.add(x)){
                // that is the dup element - which is already there
                rslt[0] = x;
            }
        }
        for(int i = 1;i <= n; i++){
            if (!seen.contains(i)){
                rslt[1] = i;
            }
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna