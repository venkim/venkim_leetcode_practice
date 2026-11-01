class Solution {
    public int minMoves(int[] nums) {
        Arrays.sort(nums);
        int rslt = 0, n = nums.length;
        for(int i = n-1; i > 0; i--){
            rslt += (nums[i] - nums[0]);
        }
        return rslt;
    }
}