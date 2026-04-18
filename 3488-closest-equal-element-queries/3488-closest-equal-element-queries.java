class Solution {
    public List<Integer> solveQueries(int[] a, int[] queries) {
        int n = a.length;
        int[] lft = new int[n];
        int[] rgt = new int[n];

        Map<Integer,Integer> pos = new HashMap<>();
        for(int i = -n; i < n; i += 1){
            if (i >= 0){
                lft[i] = pos.getOrDefault(a[i], i - n);
            }
            pos.put(a[ (i % n + n) % n] , i);
        }

        pos.clear();
        for(int i = 2*n  - 1; i >= 0; i--){
            if (i < n){
                rgt[i] = pos.getOrDefault(a[i], i + n);
            }
            pos.put(a[i % n], i);
        }

        int qlen = queries.length;
        List<Integer> rslt = new ArrayList<>();
        for(int i = 0; i < qlen; i++){
            int x = queries[i];
            if (x - lft[x] == n){
                rslt.add(-1);
            } else {
                rslt.add( Math.min(x - lft[x], rgt[x] - x));
            }
        }
        return rslt;
    }
}