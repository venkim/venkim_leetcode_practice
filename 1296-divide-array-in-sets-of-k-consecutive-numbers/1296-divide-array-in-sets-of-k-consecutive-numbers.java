class Solution {
    public boolean isPossibleDivide(int[] a, int k) {
        TreeMap<Integer,Integer> cntmap = new TreeMap<>();
        int n = a.length;
        for(int elem: a){
            cntmap.put(elem, 1 + cntmap.getOrDefault(elem, 0));
        }

        for(int elem : cntmap.keySet()){
            if (cntmap.get(elem) > 0){
                for(int j = k - 1; j > 0; j--){
                    int seqelem = elem + j;
                    if (cntmap.getOrDefault(seqelem, 0) < cntmap.get(elem)){
                        return false;
                    }
                    cntmap.put(seqelem, cntmap.get(seqelem) - cntmap.get(elem));
                }
            }
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna