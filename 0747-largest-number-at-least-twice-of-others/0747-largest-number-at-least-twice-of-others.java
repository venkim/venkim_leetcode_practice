class Solution {
    public int dominantIndex(int[] nums) {
        int maxelem = nums[0], maxind = -1;
        int n = nums.length;
        for(int i = 0; i < n; i++){
            if (nums[i] >= maxelem){
                maxelem = nums[i];
                maxind = i;
            }
        }
        
        for(int i = 0; i < n; i++){
            if (i == maxind) continue;
            if (2 * nums[i] > maxelem){
                return -1;
            }
        }
        return maxind;
    }
}