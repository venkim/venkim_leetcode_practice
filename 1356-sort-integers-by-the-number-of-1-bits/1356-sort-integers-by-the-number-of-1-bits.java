class Solution {
    public int[] sortByBits(int[] arr) {
        int n = arr.length;
        Integer[] a = new Integer[n];
        for(int i = 0; i < n; i++){
            a[i] = arr[i];
            // System.out.println("weight of a[i] = " + a[i] + " weight = " + findWeight(a[i]));
        }

        Arrays.sort(a, new Comparator<Integer>(){
            public int compare(Integer u, Integer v){
                if (findWeight(u) == findWeight(v)){
                    return u - v;
                }
                return findWeight(u) - findWeight(v);
            }
        });

        for(int i = 0; i < n; i++){
            arr[i] = a[i];
        }
        return arr;
    }
    private int findWeight(int u){
        int mask = 1, rslt = 0;
        while (u > 0){
            rslt += 1;
            // Brian kernighan's trick to reset the LSB
            u = (u & (u-1));
        }
        return rslt;
    }
}