class Solution {
    public int singleNumber(int[] nums) {
        Set<Integer> numset = new HashSet<>();
        int cand = nums[0];
        for(int num : nums){
            if (!numset.add(num)){
                numset.remove(num);
            }
        }
        return numset.iterator().next();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna