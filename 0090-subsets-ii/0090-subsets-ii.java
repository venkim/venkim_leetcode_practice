class Solution {
    public List<List<Integer>> subsetsWithDup(int[] a) {
        int n = a.length;
        Arrays.sort(a);
        List<List<Integer>> rslt = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        // For n elements, you can have (1 << n) i.e., 2 pow n (power set)
        int maxnumelems = (1 << n);
        for(int curmask = 0; curmask < maxnumelems; curmask += 1){
            int mask = 1;
            List<Integer> curr = new ArrayList<>();
            StringBuilder repr = new StringBuilder();
            for(int i = 0; i < n; i++){
                if ( (curmask & (mask << i)) != 0){
                    curr.add( a[i] );
                    repr.append("," + a[i]);
                }
            }
            if (seen.add(repr.toString())){
                rslt.add(curr);
            }
        }
        return rslt;   
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/leethub-v4/bcilpkkbokcopmabingnndookdogmbna