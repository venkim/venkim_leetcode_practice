class Solution {
    public int[] lexicographicallySmallestArray(int[] nums, int limit) {
        int[] a = nums.clone();
        Arrays.sort(a);

        List<List<Integer>> grps = new ArrayList<>();
        Map<Integer,Integer> map = new HashMap<>();
        int id = -1;

        for(int i = 0; i < a.length; i++){
            if (i == 0 || a[i] - a[i-1] > limit){
                grps.add(new ArrayList<>());
                id += 1;
            }
            grps.get(id).add( a[i] );
            map.put(a[i], id);
        }

        int[] idx = new int[grps.size()];
        for(int i = 0; i < nums.length; i++){
            int cur = map.get( nums[i] ) ;
            nums[i] = grps.get(cur).get( idx[cur] );
            idx[cur] += 1;
        }
        return nums;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna