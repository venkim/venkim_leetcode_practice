class Solution {
    public boolean isPossibleDivide(int[] nums, int k) {
        Map<Integer,Integer> cntmap = new TreeMap<>();
        for(int elem : nums){
            cntmap.put(elem, 1 + cntmap.getOrDefault(elem, 0));
        }
        for(int elem : cntmap.keySet()){
            if (cntmap.get(elem) > 0){
                for(int i = k - 1; i >= 0; --i){
                    if (cntmap.getOrDefault(elem+i, 0) < cntmap.get(elem))
                        return false;   // not enough of elem + i
                    cntmap.put(elem+i, cntmap.get(elem+i) - cntmap.get(elem));
                }
            }
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna