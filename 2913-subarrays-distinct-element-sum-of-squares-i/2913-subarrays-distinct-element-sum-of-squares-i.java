class Solution {
    public int sumCounts(List<Integer> a) {
        int n = a.size(), lft = 0, rgt = 0;
        Map<Integer,Integer> frqmap = new HashMap<>();
        int sum = 0;
        for(lft = 0; lft < n; lft += 1){
            Set<Integer> hset = new HashSet<>();
            hset.add( a.get(lft) );
            int sz = hset.size();
            sum += sz*sz;
            for(rgt = lft + 1; rgt < n; rgt += 1){
                hset.add( a.get(rgt) );
                sz = hset.size();
                sum += sz*sz;
            }
        }
        return sum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna