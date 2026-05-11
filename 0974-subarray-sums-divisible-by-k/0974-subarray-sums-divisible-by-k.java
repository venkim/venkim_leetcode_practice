class Solution {
    public int subarraysDivByK(int[] a, int k) {
        int n = a.length;
        // frq map
        Map<Integer,Integer> frqmap = new HashMap<>();
        frqmap.put(0, 1);
        int runsum = 0, rslt = 0;
        for(int i = 0; i < n; i++){
            runsum += a[i];
            int rem = ((runsum % k) + k) % k;
            if (frqmap.containsKey(rem)){
                rslt += frqmap.get(rem);
            }
            frqmap.put(rem, 1 + frqmap.getOrDefault(rem, 0));
        }
        return rslt;
    }
}