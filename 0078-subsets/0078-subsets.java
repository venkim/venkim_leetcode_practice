class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        int n = nums.length;
        int maxcount = (1 << n);
        List<List<Integer>> rslt = new ArrayList<>();
        for(int i = 0; i < maxcount; i++){
            int fullmask = i;
            List<Integer> curr = new ArrayList<>();
            for(int j = 0; j < 10; j++){
                if ( (fullmask & (1 << j)) != 0){
                    curr.add(nums[j]);
                }
            }
            rslt.add(new ArrayList<>(curr));
        }
        return rslt;
    }
}