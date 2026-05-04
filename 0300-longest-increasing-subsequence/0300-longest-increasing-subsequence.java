class Solution {
    public int lengthOfLIS(int[] a) {
        int n = a.length;
        List<Integer> t = new ArrayList<>();
        t.add( a[0] );

        for(int i = 1; i < n; i++){
            int curr = a[i];
            int sz = t.size();
            if (t.get(sz-1) < curr){
                t.add( curr );
            } else {
                int idx = getIndex(t, curr);
                t.set(idx, curr);
            }
        }
        return t.size();
    }
    private int getIndex(List<Integer> t, int val){
        int lo = 0, hi = t.size() - 1, rslt = lo;
        while (lo <= hi){
            int mid = lo + (hi - lo)/2;
            if (t.get(mid) == val){
                return mid;
            } else if (t.get(mid) < val){
                lo = mid + 1;
                rslt = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return rslt;
    }
}