class Solution {
    public int subarraysDivByK(int[] a, int k) {
        Map<Integer,Integer> frqsummap = new HashMap<>();
        frqsummap.put(0, 1);    // start of, f with 0 to 1
        int cursum = 0, n = a.length, rslt = 0;
        for(int i = 0; i < n; i++){
            cursum = (cursum + a[i]) % k;
            cursum = (cursum + k) % k;
            rslt = rslt + frqsummap.getOrDefault(cursum, 0);
            frqsummap.put(cursum, 1 + frqsummap.getOrDefault(cursum, 0));
        }
        return rslt;
    }
}