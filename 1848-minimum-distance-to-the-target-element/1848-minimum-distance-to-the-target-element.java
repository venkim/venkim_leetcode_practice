class Solution {
    public int getMinDistance(int[] nums, int target, int start) {
     
        int rslt = Integer.MAX_VALUE/2;
        for(int i = 0; i < nums.length; i++){
            if (nums[i] == target){
                rslt = Math.min(rslt, Math.abs(start - i));
            }
        }
        return rslt;
    }
}