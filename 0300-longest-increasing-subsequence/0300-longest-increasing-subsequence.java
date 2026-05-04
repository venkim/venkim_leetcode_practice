class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        List<Integer> t = new ArrayList<>();
        t.add( nums[0] );
        for(int i = 1; i < n; i++){
            int curr = nums[i];
            int sz = t.size();
            if (t.get(sz - 1) < curr){
                t.add( curr );
            } else {
                int idx = getIndex(t, curr);
                t.set(idx, curr);
            }
        }
        return t.size();
    }
    private int getIndex(List<Integer> t, int val){
        int sz = t.size();
        int lo = 0, hi = sz - 1, res = 0;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (t.get(mid) == val){
                return mid;
            } else if (t.get(mid) < val){
                res = mid + 1;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return res;
    }
}