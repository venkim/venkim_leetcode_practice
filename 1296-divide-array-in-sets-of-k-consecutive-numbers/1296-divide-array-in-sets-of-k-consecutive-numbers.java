class Solution {
    public boolean isPossibleDivide(int[] nums, int k) {
        Map<Integer,Integer> cntmap = new TreeMap<>();
        for(int ix: nums){
            cntmap.put(ix, 1 + cntmap.getOrDefault(ix, 0));
        }
        for(int key: cntmap.keySet()){
            if (cntmap.get(key) > 0){
                for(int i = k-1; i >= 0; i--){
                    if (cntmap.getOrDefault(key+i, 0) < cntmap.get(key))
                        return false;
                    cntmap.put(key+i, cntmap.get(key+i) - cntmap.get(key));
                }
            }
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna