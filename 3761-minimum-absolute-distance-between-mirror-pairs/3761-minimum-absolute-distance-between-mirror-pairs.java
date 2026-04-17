class Solution {
    public int minMirrorPairDistance(int[] a) {
        int n = a.length;
        int rslt = n + 1;
        Map<Integer, TreeSet<Integer>> mapset = new HashMap<>();
        for(int i = 0; i < n; i++){
            int elem = a[i];
            mapset.putIfAbsent(elem, new TreeSet<>());
            mapset.get(elem).add(i);
        }
        
        for(int i = 0; i < n; i++){
            int revelem = reverse(a[i]);
            TreeSet<Integer> tset = mapset.get(revelem);
            Integer reshigher = n + 1 + i;
            if (tset != null){
                reshigher = tset.higher(i);
            }
            if (reshigher != null)
                rslt = Math.min(reshigher.intValue() - i, rslt);
        }
        if (rslt != n + 1)
            return rslt;
        return -1;
    }

    private int reverse(int u){
        int val = 0;
        while (u > 0){
            int rem = u % 10;
            val = val * 10 + rem;
            u /= 10;
        }
        return val;
    }
}