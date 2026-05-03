class Solution {
    public int subarraySum(int[] a, int k) {
        Map<Integer,Integer> submap = new HashMap<>();
        int n = a.length;
        submap.put(0, 1);
        int runsum = 0, rslt = 0;
        for(int i = 0; i < n; i++){
            runsum += a[i];
            int tgt = runsum - k;
            if (submap.containsKey(tgt)){
                rslt += submap.get(tgt);
            }
            submap.put(runsum, 1 + submap.getOrDefault(runsum, 0));
        }
        return rslt;
    }
}