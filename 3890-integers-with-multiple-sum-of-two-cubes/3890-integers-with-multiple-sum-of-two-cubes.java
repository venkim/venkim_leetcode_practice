class Solution {
    public List<Integer> findGoodIntegers(int n) {
        Map<Long,Integer> frqmap = new HashMap<>();
        for(int i = 0; i*i*i*1l < n; i++){
            
            for(int j = i; j < n ; j++){
                if (sumcubes(i,j) > n*1l) break;
                frqmap.put(sumcubes(i,j), 1 + frqmap.getOrDefault(sumcubes(i,j),0));
            }
        }

        List<Integer> rslt = new ArrayList<>();
        for(Map.Entry<Long,Integer> ent: frqmap.entrySet()){
            if (ent.getValue() > 1){
                rslt.add( ent.getKey().intValue() );
            }
        }
        Collections.sort(rslt);
        return rslt;
    }
    private long sumcubes(int u, int v){
        return 1l*u*u*u + 1l*v*v*v;
    }
}