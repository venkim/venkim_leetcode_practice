class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] rslt = new int[2*n];
        for(int i  = 0; i < rslt.length; i++){
            rslt[i] = nums[i % n];
        }
        return rslt;
    }
}