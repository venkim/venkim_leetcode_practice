class Solution {
    public int majorityElement(int[] nums) {
        
        int candidate = nums[0], n = nums.length,numvotes = 1;
        for(int i = 1; i < n; i++){
            if (nums[i] == candidate){
                numvotes += 1;
            } else if (numvotes == 0){
                candidate = nums[i];
                numvotes = 1;
            } else {
                numvotes -= 1;
            }
        }
        return candidate;
    }
}