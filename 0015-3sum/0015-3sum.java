class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        int[] a = nums;
        Arrays.sort(nums);
        List<List<Integer>> rslt = new ArrayList<>();
        for(int i = 0; i < n; i++){
            if (nums[i] > 0){
                break;
            }
            if (i == 0 || a[i] != a[i-1]){
                int tgt = -a[i];
                List<List<Integer>> twolst = twoSum(nums, i+1, tgt);
                for(List<Integer> curr: twolst){
                    rslt.add( new ArrayList<>(Arrays.asList(a[i])) );
                    rslt.get( rslt.size() - 1 ).addAll(curr);
                }
            }
        }
        return rslt;
    }
    private List<List<Integer>> twoSum(int[] a, int sta, int tgt){
        int lo = sta, hi = a.length - 1;
        List<List<Integer>> rslt = new ArrayList<>();
        while (lo < hi){
            int sum = a[lo] + a[hi];
            if (sum == tgt){
                rslt.add( Arrays.asList(a[lo], a[hi]) );
                while (lo < hi && a[lo] == a[lo+1])
                    lo += 1;
                //while (lo < hi && a[hi] == a[hi-1])
                //    hi -= 1;
                lo += 1;
                hi -= 1;
            } else if (sum < tgt){
                lo += 1;
            } else {
                hi -= 1;
            }
        }
        return rslt;
    }
}