class Solution {
    public int minMergedInteger(int[] nums) {
        int n = nums.length;
        int rslt = Integer.MAX_VALUE;
        for(int i = 0; i < n; i += 2){
            int fst = nums[i];
            int scd = nums[i+1];
            int merged = Integer.parseInt( Integer.toString(fst) + Integer.toString(scd) );
            rslt = Math.min(rslt, merged);
        }
        return rslt;
    }
}