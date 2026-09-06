class Solution {
    public int largestInteger(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Set<Integer>> frqmap = new HashMap<>();
        for(int i = 0; i <= n-k; i++){

            for(int j = 0; j < k; j++){
                int elem = nums[i+j];
                frqmap.putIfAbsent(elem, new HashSet<>());
                frqmap.get(elem).add(i);
            }
        }

        int maxelem = -1;
        for(Map.Entry<Integer, Set<Integer>> ent: frqmap.entrySet()){
            if (ent.getValue().size() == 1){
                maxelem = Math.max(maxelem, ent.getKey());
            }
        }
        return maxelem;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna