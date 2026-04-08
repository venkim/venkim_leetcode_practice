class Solution {
    private static final int MOD = (int)(1e9 + 7);
    public int xorAfterQueries(int[] nums, int[][] queries) {
        int n = nums.length;
        for(int[] qry: queries){
            int lft = qry[0];
            int rgt = qry[1];
            int advk = qry[2];
            int mult = qry[3];
            for(int i = lft; i <= rgt; i += advk){
                nums[i] = (int)(((long) nums[i] * mult) % MOD);
            }
        }
        int rslt = 0;
        for(int x : nums){
            rslt ^= x;
        }
        return rslt;
    }
}