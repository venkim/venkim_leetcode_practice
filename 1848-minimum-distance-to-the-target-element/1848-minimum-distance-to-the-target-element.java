class Solution {
    public int getMinDistance(int[] nums, int target, int start) {
        List<Integer> lst = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
            if (nums[i] == target){
                lst.add(i);
            }
        }

        int rslt = Integer.MAX_VALUE/2;
        for(int x: lst){
            rslt = Math.min(rslt, Math.abs(start - x));
        }
        return rslt;
    }
}