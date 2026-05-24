class Solution {
    public int[] limitOccurrences(int[] nums, int k) {
        Map<Integer,Integer> frqmap = new TreeMap<>();
        for(int x: nums){
            frqmap.put(x, 1 + frqmap.getOrDefault(x, 0));
        }
        List<Integer> lst = new ArrayList<>();
        for(int num: frqmap.keySet()){
            for(int j = 0; j < Math.min(k, frqmap.get(num)); j++){
                lst.add(num);
            }
        }
        
        int[] rslt = new int[lst.size()];
        for(int i = 0; i < rslt.length; i++){
            rslt[i] = lst.get(i);
        }
        return rslt;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna