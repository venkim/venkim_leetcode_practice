class Solution {
    public int longestOnes(int[] nums, int k) {
        int flipcnt = 0, n = nums.length;
        int lft = 0, rgt = 0, rslt = 0;
        while (rgt < n){
            int curval = nums[rgt];
            if (curval == 0){
                flipcnt += 1;
            }
            while (flipcnt > k && lft < rgt){
                if (nums[lft] == 0){
                    flipcnt -= 1;
                }
                lft += 1;
            }
            if (flipcnt <= k)
                rslt = Math.max(rslt, rgt - lft + 1);
            rgt += 1;
        }
        return rslt;
    }
}