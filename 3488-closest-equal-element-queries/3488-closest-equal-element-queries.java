class Solution {
    public List<Integer> solveQueries(int[] a, int[] queries) {
        int n = a.length;
        int[] lft = new int[n];
        int[] rgt = new int[n];

        Map<Integer,Integer> posmap = new HashMap<>();
        for(int i = -1*n; i < n; i++){
            int x = a[ (i + n) % n];
            if (i >= 0){
                lft[i] = posmap.getOrDefault(x, i - n);
            }
            posmap.put(x, i);
        }

        posmap.clear();
        for(int i = 2*n - 1; i >= 0; i--){
            int x = a[ (i + n) % n];
            if (i < n){
                rgt[i] = posmap.getOrDefault(x, i + n);
            }
            posmap.put(x, i);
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