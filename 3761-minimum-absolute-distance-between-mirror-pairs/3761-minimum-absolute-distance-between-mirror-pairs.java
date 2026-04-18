class Solution {
    public int minMirrorPairDistance(int[] a) {
        Map<Integer,TreeSet<Integer>> tsetmap = new HashMap<>();
        int n = a.length;
        for(int i = 0; i < n; i++){
            int x = a[i];
            tsetmap.putIfAbsent(x, new TreeSet<>());
            tsetmap.get(x).add(i);
        }

        int rslt = n + 1;
        for(int i = 0; i < n; i++){
            int x = a[i];
            int revx = reverse(x);

            Integer high = 1 + n;
            TreeSet<Integer> tset = tsetmap.get(revx);
            if (tset == null) continue;
            //System.out.println("tset is not NULL");

            high = tset.higher(i);

            if (high != null && high != i){
                rslt = Math.min(rslt, high.intValue() - i);
                //System.out.println("rslt after high is " + rslt);
            } else {
                //System.out.println("high is null");
            }
        }
        if (rslt != 1 + n)
            return rslt;
        return -1;
    }
    private int reverse(int u){
        int val = 0;
        while (u > 0){
            int rem = u % 10;
            val = val*10 + rem;
            u = u/10;
        }
        return val;
    }
}