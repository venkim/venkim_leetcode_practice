class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int maxcount = (1 << n);
        List<List<Integer>> rslt = new ArrayList<>();
        Set<String> seen = new HashSet<String>();

        for(int i = 0; i < maxcount; i++){
            List<Integer> curr = new ArrayList<>();
            int fullMask = i;
            StringBuilder sb = new StringBuilder();
            sb.append("");
            for(int j = 0; j < 10; j++){
                if ( (fullMask & (1 << j)) != 0){
                    sb.append("," + nums[j]);
                    curr.add(nums[j]);
                }
            }
            if (seen.add( sb.toString() )){
                rslt.add(new ArrayList<>(curr));
            }
        }
        return rslt;
    }
}